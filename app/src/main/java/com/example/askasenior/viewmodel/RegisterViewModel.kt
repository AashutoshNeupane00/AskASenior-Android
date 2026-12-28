
package com.example.askasenior.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.askasenior.data.repository.AuthRepository
import com.example.askasenior.ui.auth.RegisterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onCollegeIdChange(value: String) = update { copy(collegeId = value) }
    fun onFullNameChange(value: String) = update { copy(fullName = value) }
    fun onEmailChange(value: String) = update { copy(email = value) }
    fun onPasswordChange(value: String) = update { copy(password = value) }
    fun onAcademicYearChange(value: String) = update { copy(academicYear = value) }

    private fun update(
        change: RegisterUiState.() -> RegisterUiState
    ) {
        _uiState.value = _uiState.value.change().copy(errorMessage = null)
    }

    private fun validate(state: RegisterUiState): String? {
        if (
            state.collegeId.isBlank() ||
            state.fullName.isBlank() ||
            state.email.isBlank() ||
            state.password.isBlank()
        ) {
            return "Please fill in all required fields."
        }

        if (state.fullName.trim().length !in 2..50) {
            return "Name must be 2 to 50 characters."
        }

        if (state.collegeId.trim().length !in 3..20) {
            return "College ID must be 3 to 20 characters."
        }

        if (
            !Regex("^\\S+@\\S+\\.\\S+$").matches(state.email.trim()) ||
            state.email.trim().length > 100
        ) {
            return "Enter a valid email address."
        }

        if (state.password.length !in 8..72) {
            return "Password must be 8 to 72 characters."
        }

        if (state.academicYear.toIntOrNull() !in 1..4) {
            return "Select academic year 1, 2, 3 or 4."
        }

        return null
    }

    fun register() {
        val state = _uiState.value
        val validationError = validate(state)

        if (validationError != null) {
            _uiState.value = state.copy(errorMessage = validationError)
            return
        }

        viewModelScope.launch {
            _uiState.value = state.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                authRepository.register(
                    collegeId = state.collegeId.trim(),
                    fullName = state.fullName.trim(),
                    email = state.email.trim(),
                    password = state.password,
                    academicYear = state.academicYear
                )

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isRegistrationSuccessful = true
                )

            } catch (exception: Exception) {
                val message = when {
                    exception.message?.contains(
                        "email address is already in use",
                        true
                    ) == true ->
                        "An account with this email already exists."

                    exception.message?.contains("network", true) == true ->
                        "Network error. Check your internet connection."

                    else ->
                        exception.message
                            ?: "Registration failed. Please try again."
                }

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = message
                )
            }
        }
    }
}
