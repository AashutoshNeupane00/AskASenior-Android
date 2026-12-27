
package com.example.askasenior

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.askasenior.data.local.TokenManager
import com.example.askasenior.data.repository.AuthRepository
import com.example.askasenior.ui.auth.LoginScreen
import com.example.askasenior.ui.theme.AskASeniorTheme
import com.example.askasenior.viewmodel.LoginViewModel

class MainActivity : ComponentActivity() {

    private val loginViewModel: LoginViewModel by lazy {
        ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(
                    modelClass: Class<T>
                ): T {
                    if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return LoginViewModel(
                            AuthRepository(),
                            TokenManager(applicationContext)
                        ) as T
                    }

                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        )[LoginViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AskASeniorTheme {
                LoginScreen(
                    viewModel = loginViewModel,
                    onLoginSuccess = {
                        // Dashboard navigation will be implemented next.
                    },
                    onRegisterClick = {
                        // Registration navigation will be implemented next.
                    }
                )
            }
        }
    }
}
