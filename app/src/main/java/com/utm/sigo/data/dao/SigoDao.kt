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

    // --- Usuario ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsuario(usuario: UsuarioEntity)

    @Query("SELECT * FROM usuarios WHERE username = :username LIMIT 1")
    fun getUsuario(username: String): Flow<UsuarioEntity?>

    @Query("DELETE FROM usuarios")
    suspend fun clearAllUsuarios()

    // --- Calificaciones (Se mantienen por si se usan a futuro) ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCalificaciones(calificaciones: List<CalificacionEntity>)

    @Query("SELECT * FROM calificaciones WHERE matricula = :matricula ORDER BY semestre DESC, materia ASC")
    fun getCalificaciones(matricula: String): Flow<List<CalificacionEntity>>

    @Query("DELETE FROM calificaciones")
    suspend fun clearAllCalificaciones()
}
