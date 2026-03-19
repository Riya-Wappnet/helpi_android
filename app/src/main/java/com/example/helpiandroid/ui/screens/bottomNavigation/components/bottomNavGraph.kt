package com.example.helpiandroid.ui.screens.bottomNavigation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.helpiandroid.ui.navigation.Routes
import com.example.helpiandroid.ui.screens.home.HomeScreen

@Composable
fun BottomNavGraph(nestedNavController: NavHostController) {
    NavHost(
        navController = nestedNavController,
        startDestination = Routes.HOME
    ) {

        // ── Home tab ──────────────────────────────────────────────────────────
        composable(Routes.HOME) {
            HomeScreen(
//                onServiceClick = { serviceId ->
//                    nestedNavController.navigate(Routes.serviceDetail(serviceId))
//                }
            )
        }
        composable(Routes.CATEGORIES) {
            Box(){
                Text("categories")
            }
        }
        composable(Routes.BOOKINGS) {
            Box(){
                Text("bookings")
            }
        }
        composable(Routes.CART) {
            Box(){
                Text("cart")
            }
        }
        composable(Routes.PROFILE) {
            Box(){
                Text("profile")
            }
        }


    }
}