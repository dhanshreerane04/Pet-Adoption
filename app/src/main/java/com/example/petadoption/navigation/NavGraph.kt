package com.example.petadoption.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.petadoption.screens.SignUpScreen
import com.example.petadoption.screens.details.DetailsScreen
import com.example.petadoption.screens.home.HomeScreen
import com.example.petadoption.screens.login.LoginScreen
import com.example.petadoption.screens.petlist.PetListScreen
import com.example.petadoption.screens.welcome.WelcomeScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.SIGNUP,
        enterTransition = { slideInVertically(initialOffsetY = { it }) },
        exitTransition = { slideOutVertically(targetOffsetY = { -it }) },
        popEnterTransition = { slideInVertically(initialOffsetY = { -it }) },
        popExitTransition = { slideOutVertically(targetOffsetY = { it }) }
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(navController = navController)
        }
        composable(Routes.SIGNUP) {
            SignUpScreen(navController = navController)
        }
        composable(Routes.WELCOME) {
            WelcomeScreen(navController = navController)
        }
        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }
        composable(
            route = Routes.PET_LIST,
            arguments = listOf(navArgument("category") { type = NavType.StringType; nullable = true })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category")
            PetListScreen(category = category, navController = navController)
        }
        composable(
            route = Routes.DETAILS,
            arguments = listOf(navArgument("petId") { type = NavType.IntType })
        ) { backStackEntry ->
            val petId = backStackEntry.arguments?.getInt("petId")
            DetailsScreen(petId = petId)
        }
    }
}

