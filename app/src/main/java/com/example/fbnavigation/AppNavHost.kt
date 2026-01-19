package com.example.fbnavigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun AppNavHost(
    navController: NavHostController,
    padding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home.route,
    ) {
        composable(Destination.Home.route) {
            HomeScreen(
                navController = navController,
                modifier = Modifier
            )
        }
        composable(Destination.Notifications.route) { NotificationsScreen(navController = navController) }
        composable(
            Destination.Detail.route,
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            val itemId = it.arguments?.getInt("itemId") ?: error("id is missing")
            ItemDetailScreen(itemId)
        }
    }
}


sealed class Destination(val route: String) {
    object Home : Destination("home")
    object Notifications : Destination("notification")
    object Detail : Destination("detail/{itemId}")

    fun createRoute(itemId: Int) = "detail/$itemId"
}

