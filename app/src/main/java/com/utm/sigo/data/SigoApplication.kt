package com.utm.sigo

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.utm.sigo.data.SigoDatabase
import com.utm.sigo.data.SigoRepository

class SigoApplication : Application() {
    lateinit var repository: SigoRepository
        private set

    override fun onCreate() {
        super.onCreate()

        try {
            // Inicializa Room en el hilo principal PERO de manera segura
            val database = Room.databaseBuilder(
                applicationContext,
                SigoDatabase::class.java,
                "sigo_db"
            )
                .fallbackToDestructiveMigration() // IMPORTANTE para desarrollo
                .allowMainThreadQueries() // Temporalmente para debugging
                .build()

            repository = SigoRepository(database.sigoDao())

        } catch (e: Exception) {
            e.printStackTrace()
            // Si Room falla, crea un repositorio mock para continuar
            repository = createMockRepository()
        }
    }

    private fun createMockRepository(): SigoRepository {
        return object : SigoRepository(null) {
            override suspend fun saveUsuario(usuario: com.utm.sigo.model.Usuario) {
                println("DEBUG: Guardando usuario mock")
            }

            override suspend fun getUsuario(matricula: String): com.utm.sigo.model.Usuario? {
                return com.utm.sigo.model.Usuario(
                    matricula = matricula,
                    nombre = "Estudiante UTM",
                    apellidos = "Demo",
                    carrera = "Ingeniería en Sistemas",
                    semestre = 6,
                    email = "$matricula@utm.edu.mx",
                    telefono = "4431234567"
                )
            }

            override suspend fun saveCalificaciones(
                matricula: String,
                calificaciones: List<com.utm.sigo.model.Calificacion>
            ) {
                println("DEBUG: Guardando calificaciones mock")
            }

            override fun getCalificaciones(matricula: String):
                    kotlinx.coroutines.flow.Flow<List<com.utm.sigo.model.Calificacion>> {
                return kotlinx.coroutines.flow.flowOf(
                    listOf(
                        com.utm.sigo.model.Calificacion(
                            id = 1,
                            materia = "Programación Orientada a Objetos",
                            codigo = "ISC-101",
                            semestre = 1,
                            calificacion = 9.5,
                            creditos = 5,
                            fecha = "2023-12-15",
                            estado = "Aprobado"
                        ),
                        com.utm.sigo.model.Calificacion(
                            id = 2,
                            materia = "Estructuras de Datos",
                            codigo = "ISC-102",
                            semestre = 2,
                            calificacion = 8.7,
                            creditos = 5,
                            fecha = "2024-06-20",
                            estado = "Aprobado"
                        )
                    )
                )
            }
        }
    }

    companion object {
        lateinit var context: Context
            private set
    }
}