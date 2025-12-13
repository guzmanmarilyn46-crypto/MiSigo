package com.utm.sigo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utm.sigo.data.SigoRepository
import com.utm.sigo.data.entities.UsuarioEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ProfileViewModel(sigoRepository: SigoRepository, username: String) : ViewModel() {

    val userProfile: StateFlow<UsuarioEntity?> = sigoRepository.getSavedUser(username)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
}
