package com.hemnath.parentalcontrol

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val screens = appScreens
    NavHost(navController = navController, startDestination = screens.first().route) {
        screens.forEach { des ->
            composable(des.route) { des.screen(navController) }
        }
    }
}