package com.utm.sigo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.utm.sigo.SigoApplication
import com.utm.sigo.viewmodel.ProfileViewModel
import com.utm.sigo.viewmodel.ViewModelFactory

@Composable
fun ProfileScreen(matricula: String) {
    val context = LocalContext.current
    val sigoRepository = (context.applicationContext as SigoApplication).repository
    val profileViewModel: ProfileViewModel = viewModel(factory = ViewModelFactory(sigoRepository, matricula))

    val userProfile by profileViewModel.userProfile.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        if (userProfile == null) {
            CircularProgressIndicator()
        } else {
            Column(horizontalAlignment = Alignment.Start, modifier = Modifier.fillMaxWidth()) {
                Text("¡BIENVENIDO, ${userProfile?.profileName?.uppercase()}!", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(24.dp))
                ProfileInfoRow("Nombre Completo", userProfile?.profileName)
                ProfileInfoRow("Usuario", userProfile?.username)
                ProfileInfoRow("Email", userProfile?.email)
                ProfileInfoRow("Perfil", userProfile?.profileName)
                ProfileInfoRow("Módulo de Acceso", userProfile?.accessModule)
                ProfileInfoRow("Roles", userProfile?.roles?.joinToString(), maxLines = 3)
                ProfileInfoRow("ID de Persona", userProfile?.id?.toString())
                ProfileInfoRow("Usuario Activo", if (userProfile?.active == true) "Sí" else "No")
                ProfileInfoRow("Registro", userProfile?.registered)
            }
        }
    }
}

@Composable
private fun ProfileInfoRow(label: String, value: String?, maxLines: Int = 1) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Text(
            text = value ?: "N/A",
            style = MaterialTheme.typography.bodyLarge,
            maxLines = maxLines
        )
    }
    Spacer(modifier = Modifier.height(12.dp))
}
