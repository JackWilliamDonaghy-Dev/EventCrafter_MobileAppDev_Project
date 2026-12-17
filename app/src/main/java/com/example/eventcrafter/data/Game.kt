package com.example.eventcrafter.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class Game(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val estDuration: Int,
    val instructions: String? = null,
    val photograph: String? = null
)
