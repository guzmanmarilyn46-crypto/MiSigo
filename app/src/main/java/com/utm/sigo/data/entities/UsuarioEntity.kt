package com.utm.sigo.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.utm.sigo.data.db.Converters

@Entity(tableName = "usuarios")
@TypeConverters(Converters::class)
data class UsuarioEntity(
    @PrimaryKey
    val username: String,
    val active: Boolean?,
    val accessModule: String?,
    val passwordId: Long?,
    val registered: String?,
    val profileName: String?,
    val email: String?,
    val id: Long?,
    val roles: List<String>?,
    val token: String,
    val lastUpdated: Long = System.currentTimeMillis()
)
