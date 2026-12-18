package com.example.eventcrafter.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EventCrafterDao {
    //Game Data interactions
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertGame(game: Game)

    @Update
    suspend fun update(game: Game)

    @Delete
    suspend fun delete(game: Game)

    @Query("SELECT * FROM games ORDER BY name ASC")
    fun getAllGames(): Flow<List<Game>>

    @Query("SELECT * FROM games WHERE id = :id")
    fun getGame(id: Int): Flow<Game?>

    //Event Data interactions
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEvent(event: Event)

    @Update
    suspend fun update(event: Event)

    @Delete
    suspend fun delete(event: Event)

    @Query("SELECT * FROM events ORDER BY name ASC")
    fun getAllEvents(): Flow<List<Event>>

    @Query("SELECT * FROM events WHERE id = :id")
    fun getEvent(id: Int): Flow<Event?>

    //EventGames Data interactions


    //@Query("SELECT * FROM eventgames")
    //    fun getEventAndGame(gameId: Int): Flow<>

    //
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEventGame(eventGame: EventGame)

    @Update(onConflict = OnConflictStrategy.IGNORE)
    suspend fun updateEventGame(eventGame: EventGame)

    @Delete
    suspend fun deleteEventGame(eventGame: EventGame)

    @Query("SELECT * FROM eventgames")
    fun getAllEventGames(): Flow<List<EventGame>>

    @Query("SELECT * FROM eventgames WHERE gameId = :gameId AND eventId = :eventId")
    fun getEventAndGame(gameId: Int, eventId: Int): Flow<EventGame?>
}