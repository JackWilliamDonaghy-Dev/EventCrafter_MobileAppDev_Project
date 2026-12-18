package com.example.eventcrafter.ui.screens

import android.window.BackEvent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventcrafter.ui.AppViewModelProvider
import com.example.eventcrafter.ui.viewmodels.AddEditGameViewModel
import com.example.eventcrafter.ui.viewmodels.GameDetails
import com.example.eventcrafter.ui.viewmodels.GameUiState
import kotlinx.coroutines.launch

@Composable
fun AddEditGameScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    canNavigateBack: Boolean = true,
    viewModel: AddEditGameViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val coroutineScope = rememberCoroutineScope()


    GameEntryBody(
        gameUiState = viewModel.gameUiState,
        onGameValueChange = viewModel::updateUiState,
        onSaveClick = {
            coroutineScope.launch {
                viewModel.saveGame()
                navigateBack()
            }
        },
        onDeleteClick = {
            coroutineScope.launch {
                viewModel.deleteGame()
                navigateBack()
            }
        },
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxWidth()
    )
}

@Composable
fun GameEntryBody(
    gameUiState: GameUiState,
    onGameValueChange: (GameDetails) -> Unit,
    onSaveClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        GameInputForm(
            gameDetails = gameUiState.gameDetails,
            onValueChange = onGameValueChange,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onSaveClick,
            enabled = gameUiState.isEntryValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
        OutlinedButton(
            onClick = onDeleteClick,
            enabled = gameUiState.isEntryValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete")
        }

        // YOUR CANCEL BUTTON WILL GO HERE
    }
}
@Composable
fun GameInputForm(
    gameDetails: GameDetails,
    modifier: Modifier = Modifier,
    onValueChange: (GameDetails) -> Unit = {},
    enabled: Boolean = true
) {
    Column(
        modifier = modifier
    ) {
        OutlinedTextField(
            value = gameDetails.name,
            onValueChange = { onValueChange(gameDetails.copy(name = it)) },
            label = { Text("Game Name") },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )

        OutlinedTextField(
            value = gameDetails.instructions,
            onValueChange = { onValueChange(gameDetails.copy(instructions = it)) },
            label = { Text("Game Instruction") },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = false,
            minLines = 3
        )

        OutlinedTextField(
            value = gameDetails.estDuration,
            onValueChange = { onValueChange(gameDetails.copy(estDuration = it)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            label = { Text("Duration (minutes)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )
    }
}