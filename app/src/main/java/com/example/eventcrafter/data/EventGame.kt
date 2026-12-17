package com.example.eventcrafter.data

import androidx.room.Entity

@Entity(primaryKeys = ["gameId","eventId"])
data class EventGame(
    val gameId: Long,
    val songId: Long,
    val reflection: String? = null
)
