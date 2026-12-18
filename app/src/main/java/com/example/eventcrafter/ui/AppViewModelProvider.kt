package com.example.eventcrafter.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.eventcrafter.EventCrafterApplication
import com.example.eventcrafter.ui.viewmodels.AddEditEventViewModel
import com.example.eventcrafter.ui.viewmodels.AddEditGameViewModel
import com.example.eventcrafter.ui.viewmodels.EventListViewModel
import com.example.eventcrafter.ui.viewmodels.GameLibraryViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            GameLibraryViewModel(EventCrafterApplication().container.eventCrafterRepository)
        }
        initializer {
            EventListViewModel(EventCrafterApplication().container.eventCrafterRepository)
        }
        initializer {
            AddEditGameViewModel(
                this.createSavedStateHandle(),
                EventCrafterApplication().container.eventCrafterRepository
            )
        }
        initializer {
            AddEditEventViewModel(
                this.createSavedStateHandle(),
                EventCrafterApplication().container.eventCrafterRepository
            )
        }
    }
}
fun CreationExtras.EventCrafterApplication(): EventCrafterApplication = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as EventCrafterApplication)