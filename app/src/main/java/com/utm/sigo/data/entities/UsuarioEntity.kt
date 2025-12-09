package com.utm.sigo.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UsuarioEntity(
    @PrimaryKey val matricula: String,
    val nombre: String,
    val apellidos: String,
    val carrera: String,
    val semestre: Int,
    val email: String,
    val telefono: String?,
    val fotoUrl: String?,
    val lastUpdated: Long = System.currentTimeMillis()
)