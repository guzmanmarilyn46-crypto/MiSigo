package com.utm.sigo.data.api

import com.utm.sigo.data.model.LoginRequest
import com.utm.sigo.data.model.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("ws/rest/auth")
    suspend fun loginUser(@Body request: LoginRequest): Response<UserResponse>
}
