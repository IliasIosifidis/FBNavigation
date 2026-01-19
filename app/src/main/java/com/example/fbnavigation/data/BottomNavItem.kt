package com.example.fbnavigation.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.fbnavigation.Destination

data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
)

val bottomNavItem = listOf(
    BottomNavItem(
        route = Destination.Home.route,
        icon = Icons.Default.Home,
        label = "home"
    ),
    BottomNavItem(
        route = Destination.Notifications.route,
        icon = Icons.Default.Notifications,
        label = "Notifications"
    )
)