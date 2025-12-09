package com.utm.sigo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.utm.sigo.data.SigoRepository
import com.utm.sigo.ui.screens.LoginScreen
import com.utm.sigo.ui.screens.MainScreen

@Composable
fun AppNavigation(repository: SigoRepository) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { matricula ->
                    // Pasar la matrícula como argumento
                    navController.navigate("main/$matricula")
                },
                repository = repository
            )
        }

        composable(
            route = "main/{matricula}",
            arguments = listOf(
                navArgument("matricula") {
                    type = NavType.StringType
                    defaultValue = "20230001"
                }
            )
        ) { backStackEntry ->
            val matricula = backStackEntry.arguments?.getString("matricula") ?: "20230001"

            MainScreen(
                matricula = matricula,
                repository = repository,
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
    }
}