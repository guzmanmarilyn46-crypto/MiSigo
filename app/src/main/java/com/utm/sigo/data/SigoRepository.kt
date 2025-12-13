package com.utm.sigo.data

import com.utm.sigo.data.dao.SigoDao
import com.utm.sigo.data.entities.UsuarioEntity
import com.utm.sigo.data.model.UserResponse
import kotlinx.coroutines.flow.Flow

class SigoRepository(private val sigoDao: SigoDao) {

    /**
     * Guarda la información del usuario de la respuesta de la API en la base de datos local.
     */
    suspend fun saveUser(userResponse: UserResponse) {
        val usuarioEntity = userResponse.toEntity()
        sigoDao.insertUsuario(usuarioEntity)
    }

    /**
     * Obtiene el perfil del usuario guardado en la base de datos local.
     */
    fun getSavedUser(username: String): Flow<UsuarioEntity?> {
        return sigoDao.getUsuario(username)
    }

    /**
     * Limpia todos los datos del usuario de la base de datos (logout).
     */
    suspend fun clearAllUserData() {
        sigoDao.clearAllUsuarios()
        // Aquí también podrías limpiar otras tablas relacionadas, como calificaciones.
    }
}

/**
 * Función de extensión para mapear la respuesta de la API (UserResponse) a la entidad de la base de datos (UsuarioEntity).
 */
private fun UserResponse.toEntity(): UsuarioEntity {
    return UsuarioEntity(
        username = this.username,
        active = this.active,
        accessModule = this.accessModule,
        passwordId = this.passwordId,
        registered = this.registered,
        profileName = this.profileName,
        email = this.email,
        id = this.id,
        roles = this.roles,
        token = this.token
    )
}
