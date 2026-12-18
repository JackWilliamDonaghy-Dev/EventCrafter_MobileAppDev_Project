package com.example.eventcrafter

import com.example.eventcrafter.ui.screens.HomeScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.eventcrafter.ui.screens.AddEditGameScreen
import com.example.eventcrafter.ui.screens.EventDetailsScreen
import com.example.eventcrafter.ui.screens.EventSetupScreen
import com.example.eventcrafter.ui.screens.GameLibraryScreen
import com.example.eventcrafter.ui.screens.ViewEventsScreen

@Composable
fun EventCrafterApp(
    navController: NavHostController = rememberNavController()
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = EventCrafterScreen.StartHome.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = EventCrafterScreen.StartHome.name) {
                HomeScreen(
                    onCreateEvent = { navController.navigate(EventCrafterScreen.EventSetup.name) },
                    onGameLibrary = { navController.navigate(EventCrafterScreen.GameLibrary.name) },
                    onViewEvents = { navController.navigate(EventCrafterScreen.ViewEvents.name) }
                )
            }
            composable(route = EventCrafterScreen.EventSetup.name) {
                EventSetupScreen(
                    navigateBack = { navController.popBackStack() },
                    onNavigateUp = { navController.navigateUp() }
                )
            }
            composable(route = EventCrafterScreen.GameLibrary.name) {
                GameLibraryScreen(
                    onAddEditGame = { navController.navigate(EventCrafterScreen.AddEditGame.name) },
                    onGameClick = {
                            navController.navigate("${EventCrafterScreen.AddEditGame.name}/$it")
                    },
                )
            }
            composable(route = EventCrafterScreen.AddEditGame.name) {
                AddEditGameScreen(
                    navigateBack = { navController.popBackStack() },
                    onNavigateUp = { navController.navigateUp() }
                )
            }
            composable(
                route = "${EventCrafterScreen.AddEditGame.name}/{gameId}",
                arguments = listOf(navArgument("gameId") {
                    type = NavType.IntType
                })
            ) {
                AddEditGameScreen(
                    navigateBack = { navController.popBackStack() },
                    onNavigateUp = { navController.navigateUp() }
                )
            }

            composable(route = EventCrafterScreen.ViewEvents.name) {
                ViewEventsScreen(
                    onAddEditEvent = {
                        navController.navigate(EventCrafterScreen.EventSetup.name)
                    },
                    onEventClick = {
                        navController.navigate("${EventCrafterScreen.EventSetup.name}/$it")
                    },
                )
            }
            composable(
                route = "${EventCrafterScreen.EventSetup.name}/{eventId}",
                arguments = listOf(navArgument("eventId") {
                    type = NavType.IntType
                })
            ) {
               EventSetupScreen(
                    navigateBack = { navController.popBackStack() },
                    onNavigateUp = { navController.navigateUp() }
                )
            }
        }
    }
}

