package com.utm.sigo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.ViewModelProvider
import com.utm.sigo.data.SigoRepository
import com.utm.sigo.model.Calificacion
import com.utm.sigo.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: SigoRepository,
    private val matricula: String
) : ViewModel() {
    private val _usuario = MutableStateFlow<Usuario?>(null)
    val usuario: StateFlow<Usuario?> = _usuario.asStateFlow()

    private val _calificaciones = MutableStateFlow<List<Calificacion>>(emptyList())
    val calificaciones: StateFlow<List<Calificacion>> = _calificaciones.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true

            // Carga usuario de la base de datos local
            val usuarioLocal = repository.getUsuario(matricula)
            _usuario.value = usuarioLocal

            // Carga calificaciones de la base de datos local
            repository.getCalificaciones(matricula).collect { califs ->
                _calificaciones.value = califs
                _isLoading.value = false
            }
        }
    }

    fun refreshData() {
        loadData()
    }

    // Factory para crear el ViewModel
    class Factory(
        private val repository: SigoRepository,
        private val matricula: String
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository, matricula) as T
        }
    }
}