package com.example.eventcrafter.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable

@Composable
fun HomeScreen(
    onCreateEvent: () -> Unit,
    onGameLibrary: () -> Unit,
    onViewEvents: () -> Unit
){
    Column {
        Text("welcome home")
        Button(onClick = onCreateEvent){Text("ToEventSetup")}
        Button(onClick = onGameLibrary){Text("ToGameLibrary")}
        Button(onClick = onViewEvents){Text("ToViewEvents")}
    }
}