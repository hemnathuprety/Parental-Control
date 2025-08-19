package com.hemnath.parentalcontrol

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import com.hemnath.parentalcontrol.ui.AppScreenTimerScreen
import com.hemnath.parentalcontrol.ui.ParentalControlsScreen

/**
 * Contract for information needed on every home navigation destination
 */
sealed interface AppDestination {
    val icon: ImageVector?
    val route: String
    val screen: @Composable (navController: NavHostController) -> Unit
}

/**
 * Parental Controls screen navigation destinations
 */
data object ParentalControlsDes : AppDestination {
    override val icon = null
    override val route = "ParentalControls"
    override val screen: @Composable (navController: NavHostController) -> Unit =
        { ParentalControlsScreen(navController = it) }
}

/**
 * Manage App Timer screen navigation destinations
 */
data object AppScreenTimerDes : AppDestination {
    override val icon = null
    override val route = "AppScreenTimer"
    override val screen: @Composable (navController: NavHostController) -> Unit =
        { AppScreenTimerScreen(navController = it) }
}


val appScreens = listOf(ParentalControlsDes, AppScreenTimerDes)
