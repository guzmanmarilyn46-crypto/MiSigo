package com.utm.sigo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utm.sigo.data.SigoRepository
import com.utm.sigo.data.api.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: SigoRepository
) : ViewModel() {
    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun login(matricula: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _loginError.value = null

            try {
                // Intenta autenticarse con la API
                val response = RetrofitClient.createMockService().login(matricula, password)

                if (response.isSuccessful && response.body()?.success == true) {
                    // Guarda el token (en una app real usarías DataStore o SecureSharedPreferences)
                    // Para este ejemplo, usamos un token mock
                    val token = response.body()?.token ?: "mock-token"

                    // Obtiene datos del usuario
                    val perfilResponse = RetrofitClient.createMockService().getPerfil(token)

                    if (perfilResponse.isSuccessful) {
                        val usuario = perfilResponse.body()!!
                        repository.saveUsuario(usuario)

                        // Obtiene calificaciones
                        val calificacionesResponse = RetrofitClient.createMockService().getCalificaciones(token)

                        if (calificacionesResponse.isSuccessful) {
                            val calificaciones = calificacionesResponse.body()!!
                            repository.saveCalificaciones(usuario.matricula, calificaciones)

                            _isAuthenticated.value = true
                        } else {
                            _loginError.value = "Error al obtener calificaciones"
                        }
                    } else {
                        _loginError.value = "Error al obtener perfil"
                    }
                } else {
                    _loginError.value = "Matrícula o contraseña incorrectos"
                }
            } catch (e: Exception) {
                _loginError.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun logout() {
        _isAuthenticated.value = false
        // En una app real, también limpiarías el token aquí
    }
}