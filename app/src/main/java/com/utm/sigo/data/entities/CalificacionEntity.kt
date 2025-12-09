package com.utm.sigo.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calificaciones")
data class CalificacionEntity(
    @PrimaryKey val id: Int,
    val matricula: String,
    val materia: String,
    val codigo: String,
    val semestre: Int,
    val calificacion: Double,
    val creditos: Int,
    val fecha: String,
    val estado: String,
    val lastUpdated: Long = System.currentTimeMillis()
)