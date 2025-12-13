package com.utm.sigo.data

import com.utm.sigo.data.api.RetrofitClient
import com.utm.sigo.data.model.LoginRequest
import com.utm.sigo.data.model.UserResponse

class AuthRepository {
    private val apiService = RetrofitClient.apiService

    suspend fun login(request: LoginRequest): Result<UserResponse> {
        return try {
            val response = apiService.loginUser(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error en el login: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
