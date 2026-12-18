package com.example.eventcrafter.ui.screens

import android.window.BackEvent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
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
        itemUiState = viewModel.gameUiState,
        onItemValueChange = viewModel::updateUiState,
        onSaveClick = {
            coroutineScope.launch {
                viewModel.saveGame()
                navigateBack()
            }
        },
        modifier = Modifier
            .padding(
                start = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
                end = innerPadding.calculateEndPadding(LocalLayoutDirection.current),
                top = innerPadding.calculateTopPadding()
            )
            .verticalScroll(rememberScrollState())
            .fillMaxWidth()
    )
}

@Composable
fun GameEntryBody(
    gameUiState: GameUiState,
    onGameValueChange: (GameDetails) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        GameInputForm(
            itemDetails = gameUiState.gameDetails,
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
        // NAME TEXT FIELD GOES HERE

        // INSTRUCTIONS TEXT FIELD GOES HERE

        // DURATION TEXT FIELD GOES HERE
    }
}