package com.example.eventcrafter.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventcrafter.data.EventCrafterRepository
import com.example.eventcrafter.data.Event
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn



class EventListViewModel(eventCrafterRepository: EventCrafterRepository) : ViewModel() {
    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
    val eventListUiState: StateFlow<EventListUiState> =
        eventCrafterRepository.getAllEvents().map { EventListUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = EventListUiState()
            )
}
data class EventListUiState(val eventList: List<Event> = listOf())