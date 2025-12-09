package com.utm.sigo.model

data class Calificacion(
    val id: Int,
    val materia: String,
    val codigo: String,
    val semestre: Int,
    val calificacion: Double,
    val creditos: Int,
    val fecha: String,
    val estado: String // Aprobado, Reprobado, Cursando
)
