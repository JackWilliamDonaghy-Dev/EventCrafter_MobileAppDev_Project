package com.example.eventcrafter.ui.viewmodels


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventcrafter.EventCrafterScreen
import com.example.eventcrafter.data.EventCrafterRepository
import com.example.eventcrafter.data.Game
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.text.toIntOrNull

data class GameUiState(
    val gameDetails: GameDetails = GameDetails(),
    val isEntryValid: Boolean = false
)

data class GameDetails(
    val id: Int = 0,
    val name: String = "",
    val estDuration: String = "",
    val instructions: String = "",
    val photograph: String? = null
)

fun GameDetails.toGame(): Game = Game(
    id = id,
    name = name,
    estDuration = estDuration.toIntOrNull() ?: 0,
    instructions = instructions,
    photograph = photograph
)

fun Game.toGameUiState(isEntryValid: Boolean = false): GameUiState =
    GameUiState(
        gameDetails = this.toGameDetails(),
        isEntryValid = isEntryValid
    )

fun Game.toGameDetails(): GameDetails = GameDetails(
    id = id,
    name = name,
    estDuration = estDuration.toString(),
    instructions = instructions?: "",
    photograph = photograph
)

class AddEditGameViewModel(
    savedStateHandle: SavedStateHandle,
    private val eventCrafterRepository: EventCrafterRepository
) : ViewModel(){

    var gameUiState by mutableStateOf(GameUiState())
        private set

    private val gameId: Int? =
        savedStateHandle["gameId"]

    init {
        if (gameId != null) {
            viewModelScope.launch {
                gameUiState = eventCrafterRepository.getGame(gameId)
                    .filterNotNull()
                    .first()
                    .toGameUiState(true)
            }
        }
    }
    private fun validateInput(
        uiState: GameDetails = gameUiState.gameDetails
    ): Boolean {
        return with(uiState) {
             name.isNotBlank() &&
             (estDuration.toIntOrNull() ?: 0) > 0
        }
    }

    fun updateUiState(gameDetails: GameDetails) {
        gameUiState = GameUiState(
            gameDetails = gameDetails,
            isEntryValid = validateInput(gameDetails)
        )
    }

    suspend fun saveGame() {
        if (validateInput()) {
            if (gameId == null) {
                eventCrafterRepository.insertGame(gameUiState.gameDetails.toGame())
            }
            else {
                eventCrafterRepository.update(gameUiState.gameDetails.toGame())
            }

        }
    }

    suspend fun deleteGame() {
        eventCrafterRepository.delete(gameUiState.gameDetails.toGame())
    }
}

