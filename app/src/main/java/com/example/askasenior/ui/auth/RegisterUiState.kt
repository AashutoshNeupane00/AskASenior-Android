
package com.example.askasenior.ui.auth

data class RegisterUiState(
    val collegeId: String = "",
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val academicYear: String = "1",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isRegistrationSuccessful: Boolean = false
)
