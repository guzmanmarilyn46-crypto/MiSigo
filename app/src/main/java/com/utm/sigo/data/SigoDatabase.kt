package com.utm.sigo.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.utm.sigo.data.dao.SigoDao
import com.utm.sigo.data.db.Converters
import com.utm.sigo.data.entities.CalificacionEntity
import com.utm.sigo.data.entities.UsuarioEntity

@Database(
    entities = [UsuarioEntity::class, CalificacionEntity::class],
    version = 2, // Incrementar la versión por el cambio en la entidad
    exportSchema = false
)
@TypeConverters(Converters::class)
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
                    .fallbackToDestructiveMigration() // Resetea la BD en cambios de versión
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
