package com.example.helpiandroid.ui.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.helpiandroid.ui.screens.authentication.login.LoginScreen
import com.example.helpiandroid.ui.screens.bottomNavigation.BottomNavigationScreen


@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.BOTTOMBAR) {
            BottomNavigationScreen()
        }
    }
}