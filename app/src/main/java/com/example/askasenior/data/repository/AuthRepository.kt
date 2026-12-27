
package com.example.askasenior.data.repository

import com.example.askasenior.data.model.LoginRequest
import com.example.askasenior.data.remote.ApiService
import com.example.askasenior.data.remote.RetrofitClient
import okhttp3.MultipartBody
import okhttp3.RequestBody

class AuthRepository(
    private val apiService: ApiService =
        RetrofitClient.retrofit.create(ApiService::class.java)
) {

    suspend fun login(request: LoginRequest) =
        apiService.login(request)

    suspend fun register(
        collegeId: RequestBody,
        fullName: RequestBody,
        email: RequestBody,
        password: RequestBody,
        academicYear: RequestBody,
        profilePicture: MultipartBody.Part
    ) = apiService.register(
        collegeId,
        fullName,
        email,
        password,
        academicYear,
        profilePicture
    )

    suspend fun getCurrentUser() =
        apiService.getCurrentUser()
}
