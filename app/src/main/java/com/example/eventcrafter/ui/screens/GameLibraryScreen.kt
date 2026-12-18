package com.example.eventcrafter.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventcrafter.ui.AppViewModelProvider
import com.example.eventcrafter.ui.viewmodels.GameLibraryViewModel

@Composable
fun GameLibraryScreen(
    onAddEditGame: () -> Unit,
    viewModel: GameLibraryViewModel = viewModel(factory = AppViewModelProvider.Factory)
){
    val gameLibraryUiState by viewModel.gameLibraryUiState.collectAsState()
    Column {
        Text("Game Library Screen")
        Button(onClick = onAddEditGame) { Text("ToAddEditGame") }
        Text("Number of Games - ${gameLibraryUiState.gameList.size}")
    }
}