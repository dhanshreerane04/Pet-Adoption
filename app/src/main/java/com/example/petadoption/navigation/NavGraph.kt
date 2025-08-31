package com.example.petadoption.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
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
    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME,
        enterTransition = { slideInVertically(initialOffsetY = { it }) },
        exitTransition = { slideOutVertically(targetOffsetY = { -it }) },
        popEnterTransition = { slideInVertically(initialOffsetY = { -it }) },
        popExitTransition = { slideOutVertically(targetOffsetY = { it }) }
    ) {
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
