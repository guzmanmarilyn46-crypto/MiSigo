package com.utm.sigo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.utm.sigo.data.SigoRepository

/**
 * Factory para crear ViewModels con dependencias.
 * @param repository La instancia de SigoRepository.
 * @param username El nombre de usuario (matrícula), requerido para ProfileViewModel.
 */
class ViewModelFactory(
    private val repository: SigoRepository,
    private val username: String? = null
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(repository) as T
            }
            modelClass.isAssignableFrom(ProfileViewModel::class.java) -> {
                if (username == null) {
                    throw IllegalArgumentException("Username is required for ProfileViewModel")
                }
                ProfileViewModel(repository, username) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
