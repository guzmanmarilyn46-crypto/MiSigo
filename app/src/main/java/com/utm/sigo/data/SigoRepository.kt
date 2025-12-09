package com.utm.sigo.data

import com.utm.sigo.data.dao.SigoDao
import com.utm.sigo.model.Calificacion
import com.utm.sigo.model.Usuario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

open class SigoRepository(
    private val sigoDao: SigoDao? = null
) {
    // Usuario
    open suspend fun saveUsuario(usuario: Usuario) {
        sigoDao?.insertUsuario(usuario.toEntity())
    }

    open suspend fun getUsuario(matricula: String): Usuario? {
        return sigoDao?.getUsuario(matricula)?.toModel()
    }

    // Calificaciones
    open suspend fun saveCalificaciones(matricula: String, calificaciones: List<Calificacion>) {
        sigoDao?.insertCalificaciones(calificaciones.map { it.toEntity(matricula) })
    }

    open fun getCalificaciones(matricula: String): Flow<List<Calificacion>> {
        return sigoDao?.getCalificaciones(matricula)?.map { entities ->
            entities.map { it.toModel() }
        } ?: emptyFlow()
    }

    open suspend fun clearUserData(matricula: String) {
        sigoDao?.clearCalificaciones(matricula)
        sigoDao?.clearUsuarios()
    }
}

// Extension functions
private fun Usuario.toEntity(): com.utm.sigo.data.entities.UsuarioEntity {
    return com.utm.sigo.data.entities.UsuarioEntity(
        matricula = matricula,
        nombre = nombre,
        apellidos = apellidos,
        carrera = carrera,
        semestre = semestre,
        email = email,
        telefono = telefono,
        fotoUrl = null
    )
}

private fun com.utm.sigo.data.entities.UsuarioEntity.toModel(): Usuario {
    return Usuario(
        matricula = matricula,
        nombre = nombre,
        apellidos = apellidos,
        carrera = carrera,
        semestre = semestre,
        email = email,
        telefono = telefono,
        fotoUrl = null
    )
}

private fun Calificacion.toEntity(matricula: String): com.utm.sigo.data.entities.CalificacionEntity {
    return com.utm.sigo.data.entities.CalificacionEntity(
        id = id,
        matricula = matricula,
        materia = materia,
        codigo = codigo,
        semestre = semestre,
        calificacion = calificacion,
        creditos = creditos,
        fecha = fecha,
        estado = estado
    )
}

private fun com.utm.sigo.data.entities.CalificacionEntity.toModel(): Calificacion {
    return Calificacion(
        id = id,
        materia = materia,
        codigo = codigo,
        semestre = semestre,
        calificacion = calificacion,
        creditos = creditos,
        fecha = fecha,
        estado = estado
    )
}