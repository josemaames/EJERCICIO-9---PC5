package upch.jamesss.gymtrack

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {

        composable("inicio") {
            HomeScreen(navController)
        }

        composable("detalles") {
            DetailScreen(navController)
        }
    }
}