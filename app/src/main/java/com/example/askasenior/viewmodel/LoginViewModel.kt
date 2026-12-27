
package com.example.askasenior.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.askasenior.data.local.TokenManager
import com.example.askasenior.data.model.LoginRequest
import com.example.askasenior.data.repository.AuthRepository
import com.example.askasenior.ui.auth.LoginUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.value = _uiState.value.copy(
            email = email,
            errorMessage = null
        )
    }

    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(
            password = password,
            errorMessage = null
        )
    }

    fun login() {
        val currentState = _uiState.value

        if (currentState.email.isBlank() ||
            currentState.password.isBlank()
        ) {
            _uiState.value = currentState.copy(
                errorMessage = "Please enter your email and password."
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = currentState.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response = authRepository.login(
                    LoginRequest(
                        email = currentState.email.trim(),
                        password = currentState.password
                    )
                )

                if (response.isSuccessful) {
                    val authResponse = response.body()
                        ?: throw Exception("Empty server response")

                    tokenManager.saveToken(authResponse.token)

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isLoginSuccessful = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = if (response.code() == 401) {
                            "Invalid email or password."
                        } else {
                            "Login failed. Please try again."
                        }
                    )
                }
            } catch (exception: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = exception.message
                        ?: "Something went wrong. Please try again."
                )
            }
        }
    }
}
