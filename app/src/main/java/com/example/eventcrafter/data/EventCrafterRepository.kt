package com.example.eventcrafter.data

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

interface EventCrafterRepository {

    //Game Data interactions
    suspend fun insertGame(game: Game)

    suspend fun update(game: Game)

    suspend fun delete(game: Game)

    fun getAllGames(): Flow<List<Game>>

    fun getGame(id: Int): Flow<Game?>

    //Event Data interactions
    suspend fun insertEvent(event: Event)

    suspend fun update(event: Event)

    suspend fun delete(event: Event)

    fun getAllEvents(): Flow<List<Event>>

    fun getEvent(id: Int): Flow<Event?>

    //EventGames Data interactions
    suspend fun insertEventGame(eventGame: EventGame)

    suspend fun updateEventGame(eventGame: EventGame)

    suspend fun deleteEventGame(eventGame: EventGame)

    fun getAllEventGames(): Flow<List<EventGame>>

    fun getEventAndGame(gameId: Int, eventId: Int): Flow<EventGame?>
}