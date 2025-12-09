package com.utm.sigo.model

data class Usuario(
    val matricula: String,
    val nombre: String,
    val apellidos: String,
    val carrera: String,
    val semestre: Int,
    val email: String,
    val telefono: String? = null,
    val fotoUrl: String? = null
)