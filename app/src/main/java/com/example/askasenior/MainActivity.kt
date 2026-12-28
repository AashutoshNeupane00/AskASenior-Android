
package com.example.askasenior

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.askasenior.data.repository.AuthRepository
import com.example.askasenior.ui.auth.LoginScreen
import com.example.askasenior.ui.auth.RegisterScreen
import com.example.askasenior.ui.theme.AskASeniorTheme
import com.example.askasenior.viewmodel.LoginViewModel
import com.example.askasenior.viewmodel.RegisterViewModel

class MainActivity : ComponentActivity() {

    private val authRepository by lazy { AuthRepository() }

    private val loginViewModel: LoginViewModel by lazy {
        ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return LoginViewModel(authRepository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        )[LoginViewModel::class.java]
    }

    private val registerViewModel: RegisterViewModel by lazy {
        ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(RegisterViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return RegisterViewModel(authRepository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        )[RegisterViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AskASeniorTheme {
                val navController = rememberNavController()

                val currentUser = authRepository.getCurrentUser()
                val startDestination = if (currentUser != null) "home" else "login"

                NavHost(
                    navController = navController,
                    startDestination = startDestination
                ) {
                    composable("login") {
                        LoginScreen(
                            viewModel = loginViewModel,
                            onLoginSuccess = { role ->
                                val destination = when (role) {
                                    "junior" -> "junior"
                                    "senior" -> "senior"
                                    "admin" -> "admin"
                                    else -> "login"
                                }

                                navController.navigate(destination) {
                                    popUpTo("login") { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                            onRegisterClick = {
                                navController.navigate("register")
                            }
                        )
                    }

                    composable("register") {
                        RegisterScreen(
                            viewModel = registerViewModel,
                            onRegistrationSuccess = {
                                navController.navigate("home") {
                                    popUpTo("login") { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                            onLoginClick = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable("home") {
                        RoleHomeScreen(
                            title = "Welcome to Ask a Senior!",
                            role = "Authenticated user",
                            onLogout = {
                                authRepository.logout()
                                navController.navigate("login") {
                                    popUpTo("home") { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable("junior") {
                        RoleHomeScreen(
                            title = "Junior Dashboard",
                            role = "Junior",
                            onLogout = {
                                authRepository.logout()
                                navController.navigate("login") {
                                    popUpTo("junior") { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable("senior") {
                        RoleHomeScreen(
                            title = "Senior Dashboard",
                            role = "Senior",
                            onLogout = {
                                authRepository.logout()
                                navController.navigate("login") {
                                    popUpTo("senior") { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable("admin") {
                        RoleHomeScreen(
                            title = "Admin Dashboard",
                            role = "Admin",
                            onLogout = {
                                authRepository.logout()
                                navController.navigate("login") {
                                    popUpTo("admin") { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@androidx.compose.runtime.Composable
private fun RoleHomeScreen(
    title: String,
    role: String,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall
        )

        Text("Role: $role")
        Text("Dashboard will be implemented in Sprint 2.")

        Button(onClick = onLogout) {
            Text("Logout")
        }
    }
}