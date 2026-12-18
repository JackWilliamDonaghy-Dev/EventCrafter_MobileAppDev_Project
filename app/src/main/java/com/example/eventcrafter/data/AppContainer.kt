package com.example.eventcrafter.data

import android.content.Context

interface AppContainer {
    val eventCrafterRepository: EventCrafterRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    override val eventCrafterRepository: EventCrafterRepository by lazy {
        OfflineEventCrafterRepository(EventCrafterDatabase.getDatabase(context).eventCrafterDao())
    }
}