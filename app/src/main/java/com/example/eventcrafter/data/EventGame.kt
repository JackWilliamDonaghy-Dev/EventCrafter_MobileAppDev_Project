package com.example.eventcrafter.data

import androidx.room.Entity

@Entity(primaryKeys = ["gameId","eventId"], tableName = "eventgames")
data class EventGame(
    val gameId: Int,
    val eventId: Int,
    val reflection: String? = null
)
