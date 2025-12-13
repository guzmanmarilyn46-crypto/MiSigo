package com.utm.sigo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utm.sigo.data.AuthRepository
import com.utm.sigo.data.SigoRepository
import com.utm.sigo.data.model.LoginRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val sigoRepository: SigoRepository) : ViewModel() {

    private val authRepository = AuthRepository()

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

            val request = LoginRequest(username = matricula, password = password)
            val result = authRepository.login(request)

            result.onSuccess { userResponse ->
                // Guardar la información del usuario en la base de datos
                sigoRepository.saveUser(userResponse)
                _isAuthenticated.value = true
            }.onFailure {
                _loginError.value = it.message ?: "Matrícula o contraseña incorrectos"
            }

            _isLoading.value = false
        }
    }

    fun logout() {
        viewModelScope.launch {
            sigoRepository.clearAllUserData()
            _isAuthenticated.value = false
        }
    }
}
