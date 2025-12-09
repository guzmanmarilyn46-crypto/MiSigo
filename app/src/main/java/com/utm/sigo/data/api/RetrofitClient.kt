package com.utm.sigo.data.api

import com.utm.sigo.model.Calificacion
import com.utm.sigo.model.Usuario
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // URL base - CAMBIAR POR LA URL REAL DE SIGO
    private const val BASE_URL = "https://api.sigo.utm.edu.mx/api/"

    val instance: SigoApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SigoApiService::class.java)
    }

    // Para pruebas sin conexión a internet
    fun createMockService(): SigoApiService {
        return object : SigoApiService {
            override suspend fun login(matricula: String, password: String) =
                Response.success(LoginResponse(true, "mock-token-123", "Login exitoso"))

            override suspend fun getPerfil(token: String) =
                Response.success(
                    Usuario(
                        matricula = "20230001",
                        nombre = "Juan",
                        apellidos = "Pérez López",
                        carrera = "Ingeniería en Sistemas Computacionales",
                        semestre = 6,
                        email = "juan.perez@utm.edu.mx",
                        telefono = "4431234567"
                    )
                )

            override suspend fun getCalificaciones(token: String) =
                Response.success(
                    listOf(
                        Calificacion(
                            id = 1,
                            materia = "Programación Orientada a Objetos",
                            codigo = "ISC-101",
                            semestre = 1,
                            calificacion = 9.5,
                            creditos = 5,
                            fecha = "2023-12-15",
                            estado = "Aprobado"
                        ),
                        Calificacion(
                            id = 2,
                            materia = "Estructuras de Datos",
                            codigo = "ISC-102",
                            semestre = 2,
                            calificacion = 8.7,
                            creditos = 5,
                            fecha = "2024-06-20",
                            estado = "Aprobado"
                        ),
                        Calificacion(
                            id = 3,
                            materia = "Bases de Datos",
                            codigo = "ISC-201",
                            semestre = 3,
                            calificacion = 9.0,
                            creditos = 6,
                            fecha = "2024-12-18",
                            estado = "Aprobado"
                        )
                    )
                )
        }
    }
}