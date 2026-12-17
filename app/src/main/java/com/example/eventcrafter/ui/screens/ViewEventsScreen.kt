package com.example.eventcrafter.ui.screens

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable

@Composable
fun ViewEventsScreen(
    onEventDetails: () -> Unit,
){
    Column {
        Text("View Events Screen")
        Button(onClick = onEventDetails){Text("ToEventDetails")}
    }
}