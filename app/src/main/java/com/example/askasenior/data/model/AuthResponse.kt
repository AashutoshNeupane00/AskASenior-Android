
package com.example.askasenior.data.model

data class AuthResponse(
    val token: String,
    val user: User
)

data class UserResponse(
    val user: User
)
