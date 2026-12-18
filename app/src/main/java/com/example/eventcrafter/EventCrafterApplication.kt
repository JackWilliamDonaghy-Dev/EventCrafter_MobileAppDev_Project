package com.example.eventcrafter

import android.app.Application
import com.example.eventcrafter.data.AppContainer
import com.example.eventcrafter.data.AppDataContainer

class EventCrafterApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}