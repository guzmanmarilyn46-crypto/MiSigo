package com.utm.sigo.data.api

import com.utm.sigo.model.Calificacion
import com.utm.sigo.model.Usuario
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

// NOTA: Esta es una API simulada. En un caso real, usarías la API real de SIGO
interface SigoApiService {
    @FormUrlEncoded
    @POST("auth/login")
    suspend fun login(
        @Field("matricula") matricula: String,
        @Field("password") password: String
    ): Response<LoginResponse>

    @GET("usuario/perfil")
    suspend fun getPerfil(@Header("Authorization") token: String): Response<Usuario>

    @GET("usuario/calificaciones")
    suspend fun getCalificaciones(@Header("Authorization") token: String): Response<List<Calificacion>>
}

data class LoginResponse(
    val success: Boolean,
    val token: String?,
    val message: String?
)