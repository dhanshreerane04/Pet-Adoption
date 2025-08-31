package com.example.petadoption.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.petadoption.screens.details.DetailsScreen
import com.example.petadoption.screens.home.HomeScreen
import com.example.petadoption.screens.welcome.WelcomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) {
            WelcomeScreen(navController = navController)
        }
        composable(Routes.HOME) {
            HomeScreen()
        }
        composable(Routes.DETAILS) {
            DetailsScreen()
        }
    }
}
