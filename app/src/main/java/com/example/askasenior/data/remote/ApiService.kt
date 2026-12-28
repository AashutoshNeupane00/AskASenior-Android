package com.example.askasenior.data.remote

import com.example.askasenior.data.model.AuthResponse
import com.example.askasenior.data.model.LoginRequest
import com.example.askasenior.data.model.UserResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    @Multipart
    @POST("api/auth/register")
    suspend fun register(
        @Part("collegeId") collegeId: RequestBody,
        @Part("fullName") fullName: RequestBody,
        @Part("email") email: RequestBody,
        @Part("password") password: RequestBody,
        @Part("academicYear") academicYear: RequestBody,
        @Part profilePicture: MultipartBody.Part
    ): Response<AuthResponse>

    @GET("api/auth/me")
    suspend fun getCurrentUser(): Response<UserResponse>
}
