package com.example.helpiandroid.ui.screens.bottomNavigation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.helpiandroid.ui.navigation.Routes

data class BottomNavItemData(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: String,
)

object BottomNavItems {
    val items = listOf(
        BottomNavItemData("Home", Icons.Filled.Home, Icons.Outlined.Home, Routes.HOME),
        BottomNavItemData("Categories", Icons.Filled.Call, Icons.Outlined.Call, Routes.CATEGORIES),
        BottomNavItemData(
            "Bookings",
            Icons.Filled.DateRange,
            Icons.Outlined.DateRange,
            Routes.BOOKINGS
        ),
        BottomNavItemData(
            "Cart",
            Icons.Filled.ShoppingCart,
            Icons.Outlined.ShoppingCart,
            Routes.CART
        ),
        BottomNavItemData(
            "Profile",
            Icons.Filled.AccountCircle,
            Icons.Outlined.AccountCircle,
            Routes.PROFILE
        ),
    )

    // Sub-screen routes — bottom bar will be hidden on these
    val hiddenRoutes = listOf(
        Routes.BOTTOMBAR,
        Routes.HOME,
        Routes.BOOKINGS,
        Routes.CATEGORIES,
        Routes.CART,
        Routes.PROFILE,

        )
}