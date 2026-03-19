package com.example.helpiandroid.ui.screens.bottomNavigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.helpiandroid.ui.navigation.Routes
import com.example.helpiandroid.ui.screens.bottomNavigation.components.BottomNavGraph
import com.example.helpiandroid.ui.screens.bottomNavigation.components.BottomNavItem
import com.example.helpiandroid.ui.screens.bottomNavigation.components.BottomNavItemData
import com.example.helpiandroid.ui.screens.bottomNavigation.components.BottomNavItems



@Composable
@Preview()
fun BottomNavigationScreen() {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }
    val items = remember { BottomNavItems.items }

    // Nested NavController — lives here, never passed down to screens
    val nestedNavController = rememberNavController()

    // Keep tab highlight in sync when user presses hardware back from a sub-screen
    val backStackEntry by nestedNavController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val syncedIndex = items.indexOfFirst { it.route == currentRoute }
    if (syncedIndex != -1) selectedIndex = syncedIndex

    // Hide bottom bar when on any sub-screen
    val showBottomBar =  currentRoute in BottomNavItems.hiddenRoutes

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(), bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    items = items, selectedIndex = selectedIndex, onItemSelected = { index ->
                        if (index == selectedIndex) return@BottomNavBar
                        selectedIndex = index
                        nestedNavController.navigate(items[index].route) {
                            // Pop to tab root so switching tabs doesn't build a huge back stack
                            popUpTo(nestedNavController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true  // Restore tab's previous state when switching back
                        }
                    })
            }
        }) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            BottomNavGraph(nestedNavController = nestedNavController)
        }
    }
}




@Composable
fun BottomNavBar(
    items: List<BottomNavItemData>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 8.dp)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 10.dp, horizontal = 20.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            items.forEachIndexed { index, item ->
                BottomNavItem(
                    item = item,
                    isSelected = index == selectedIndex,
                    onClick = { onItemSelected(index) },
                )
            }
        }
    }
}


