package com.madar.madartask.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.madar.madartask.presentation.display.DisplayUsersScreen
import com.madar.madartask.presentation.input.InputUserScreen

object Destinations {
    const val INPUT_USER = "input_user"
    const val DISPLAY_USERS = "display_users"
}

@Composable
fun Navigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.INPUT_USER
    ) {
        composable(Destinations.INPUT_USER) {
            InputUserScreen(
                onNavigateToDisplay = {
                    navController.navigate(Destinations.DISPLAY_USERS) {
                        // Clear back stack to prevent multiple instances
                        popUpTo(Destinations.INPUT_USER) { inclusive = false }
                    }
                }
            )
        }
        
        composable(Destinations.DISPLAY_USERS) {
            DisplayUsersScreen(
                onNavigateToInput = {
                    navController.navigate(Destinations.INPUT_USER) {
                        popUpTo(Destinations.DISPLAY_USERS) { inclusive = false }
                    }
                }
            )
        }
    }
}