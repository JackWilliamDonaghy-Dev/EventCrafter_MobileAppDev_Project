package com.example.eventcrafter.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventcrafter.data.EventCrafterRepository
import com.example.eventcrafter.data.Game
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn



class GameLibraryViewModel(eventCrafterRepository: EventCrafterRepository) : ViewModel() {
    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
    val gameLibraryUiState: StateFlow<GameLibraryUiState> =
        eventCrafterRepository.getAllGames().map { GameLibraryUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = GameLibraryUiState()
            )
}
data class GameLibraryUiState(val gameList: List<Game> = listOf())