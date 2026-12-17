package com.example.eventcrafter

import android.widget.Button
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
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
                Column {
                    Text("welcome home")
                    Button(onClick = {navController.navigate(EventCrafterScreen.EventSetup.name)}){Text("ToEventSetup")}
                    Button(onClick = {navController.navigate(EventCrafterScreen.GameLibrary.name)}){Text("ToGameLibrary")}
                    Button(onClick = {navController.navigate(EventCrafterScreen.ViewEvents.name)}){Text("ToViewEvents")}


                }
            }
            composable(route = EventCrafterScreen.EventSetup.name) { Text("EventSetup") }
            composable(route = EventCrafterScreen.GameLibrary.name) { Text("EventGameLibrary") }
            composable(route = EventCrafterScreen.AddEditGame.name) { Text("EventAddEditGame") }
            composable(route = EventCrafterScreen.ViewEvents.name) { Text("EventViewEvents") }
            composable(route = EventCrafterScreen.EventDetails.name) { Text("EventEventDetails") }
        }
    }
}

