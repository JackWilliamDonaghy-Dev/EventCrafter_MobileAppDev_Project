package com.example.eventcrafter.ui.viewmodels


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.eventcrafter.data.EventCrafterRepository
import com.example.eventcrafter.data.Game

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

class AddEditGameViewModel(
    private val eventCrafterRepository: EventCrafterRepository
) : ViewModel(){

    var gameUiState by mutableStateOf(GameUiState())
        private set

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
            eventCrafterRepository.insertGame(gameUiState.gameDetails.toGame())
        }
    }
}

