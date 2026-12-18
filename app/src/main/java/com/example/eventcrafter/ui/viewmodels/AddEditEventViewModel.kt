package com.example.eventcrafter.ui.viewmodels


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventcrafter.EventCrafterScreen
import com.example.eventcrafter.data.EventCrafterRepository
import com.example.eventcrafter.data.Event
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.lang.System.currentTimeMillis
import java.sql.Date
import kotlin.text.toIntOrNull

data class EventUiState(
    val eventDetails: EventDetails = EventDetails(),
    val isEntryValid: Boolean = false
)

data class EventDetails(
    val id: Int = 0,
    val name: String = "",
    val givenDuration: String = "",
    val reflection: String? = "",
    val date: Long = currentTimeMillis()
)

fun EventDetails.toEvent(): Event = Event(
    id = id,
    name = name,
    givenDuration = givenDuration.toIntOrNull() ?: 0,
    reflection = reflection,
    date = date
)

fun Event.toEventUiState(isEntryValid: Boolean = false): EventUiState =
    EventUiState(
        eventDetails = this.toEventDetails(),
        isEntryValid = isEntryValid
    )

fun Event.toEventDetails(): EventDetails = EventDetails(
    id = id,
    name = name,
    givenDuration = givenDuration.toString(),
    reflection = reflection?: "",
    date = date
)

class AddEditEventViewModel(
    savedStateHandle: SavedStateHandle,
    private val eventCrafterRepository: EventCrafterRepository
) : ViewModel(){

    var eventUiState by mutableStateOf(EventUiState())
        private set

    private val eventId: Int? =
        savedStateHandle["eventId"]

    init {
        if (eventId != null) {
            viewModelScope.launch {
                eventUiState = eventCrafterRepository.getEvent(eventId)
                    .filterNotNull()
                    .first()
                    .toEventUiState(true)
            }
        }
    }
    private fun validateInput(
        uiState: EventDetails = eventUiState.eventDetails
    ): Boolean {
        return with(uiState) {
             name.isNotBlank() &&
             (givenDuration.toIntOrNull() ?: 0) > 0
        }
    }

    fun updateUiState(eventDetails: EventDetails) {
        eventUiState = EventUiState(
            eventDetails = eventDetails,
            isEntryValid = validateInput(eventDetails)
        )
    }

    suspend fun saveEvent() {
        if (validateInput()) {
            if (eventId == null) {
                eventCrafterRepository.insertEvent(eventUiState.eventDetails.toEvent())
            }
            else {
                eventCrafterRepository.update(eventUiState.eventDetails.toEvent())
            }

        }
    }

    suspend fun deleteEvent() {
        eventCrafterRepository.delete(eventUiState.eventDetails.toEvent())
    }
}

