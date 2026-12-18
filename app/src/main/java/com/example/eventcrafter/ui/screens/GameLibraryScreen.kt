package com.example.eventcrafter.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventcrafter.data.Game
import com.example.eventcrafter.ui.AppViewModelProvider
import com.example.eventcrafter.ui.viewmodels.GameLibraryViewModel

@Composable
fun GameLibraryScreen(
    onAddEditGame: () -> Unit,
    viewModel: GameLibraryViewModel = viewModel(factory = AppViewModelProvider.Factory),
    onGameClick: (Int) -> Unit
){
    val gameLibraryUiState by viewModel.gameLibraryUiState.collectAsState()
    Column {
        Text("Game Library Screen")
        Button(onClick = onAddEditGame) { Text("ToAddEditGame") }
        Text("Number of Games - ${gameLibraryUiState.gameList.size}")
        GameList(
            gameList = gameLibraryUiState.gameList,
            onGameClick = { onGameClick(it.id) },
            modifier = Modifier.padding(horizontal = 8.dp),

        )
    }
}

@Composable
private fun GameList(
    gameList: List<Game>,
    onGameClick: (Game) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(items = gameList, key = { it.id }) { game ->
            InventoryGame(game = game,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable { onGameClick(game) })
        }
    }
}

@Composable
private fun InventoryGame(
    game: Game, modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = game.name,
                    style = MaterialTheme.typography.titleLarge,
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = "${game.estDuration} min",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}