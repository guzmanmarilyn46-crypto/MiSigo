package com.utm.sigo

import android.app.Application
import com.utm.sigo.data.SigoDatabase
import com.utm.sigo.data.SigoRepository

class SigoApplication : Application() {

    // Instancia de la base de datos, creada de forma lazy (solo cuando se necesita)
    private val database by lazy { SigoDatabase.getDatabase(this) }

    // Instancia del repositorio, que depende de la base de datos
    val repository by lazy { SigoRepository(database.sigoDao()) }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: SigoApplication
            private set
    }
}
