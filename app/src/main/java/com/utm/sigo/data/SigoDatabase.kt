package com.utm.sigo.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.utm.sigo.data.dao.SigoDao
import com.utm.sigo.data.entities.CalificacionEntity
import com.utm.sigo.data.entities.UsuarioEntity

@Database(
    entities = [UsuarioEntity::class, CalificacionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SigoDatabase : RoomDatabase() {
    abstract fun sigoDao(): SigoDao

    companion object {
        @Volatile
        private var INSTANCE: SigoDatabase? = null

        fun getDatabase(context: Context): SigoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SigoDatabase::class.java,
                    "sigo_db"
                )
                    .fallbackToDestructiveMigration() // Esto resetea la BD si hay cambios
                    .allowMainThreadQueries() // Temporal para debugging
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}