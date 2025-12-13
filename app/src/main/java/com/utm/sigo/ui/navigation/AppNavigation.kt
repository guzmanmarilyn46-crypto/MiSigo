package com.utm.sigo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.utm.sigo.ui.screens.LoginScreen
import com.utm.sigo.ui.screens.MainScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { matricula ->
                    navController.navigate("main/$matricula") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = "main/{matricula}",
            arguments = listOf(
                navArgument("matricula") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val matricula = backStackEntry.arguments?.getString("matricula")
                ?: return@composable

            MainScreen(
                matricula = matricula,
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("main/$matricula") { inclusive = true }
                    }
                }
            )
        }
    }
}
