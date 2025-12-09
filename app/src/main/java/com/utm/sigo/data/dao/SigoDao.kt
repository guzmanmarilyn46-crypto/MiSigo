package com.utm.sigo.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.utm.sigo.data.entities.CalificacionEntity
import com.utm.sigo.data.entities.UsuarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SigoDao {
    // Usuario
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsuario(usuario: UsuarioEntity)

    @Query("SELECT * FROM usuarios WHERE matricula = :matricula")
    suspend fun getUsuario(matricula: String): UsuarioEntity?

    @Query("DELETE FROM usuarios")
    suspend fun clearUsuarios()

    // Calificaciones
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCalificacion(calificacion: CalificacionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCalificaciones(calificaciones: List<CalificacionEntity>)

    @Query("SELECT * FROM calificaciones WHERE matricula = :matricula ORDER BY semestre DESC, materia ASC")
    fun getCalificaciones(matricula: String): Flow<List<CalificacionEntity>>

    @Query("DELETE FROM calificaciones WHERE matricula = :matricula")
    suspend fun clearCalificaciones(matricula: String)
}