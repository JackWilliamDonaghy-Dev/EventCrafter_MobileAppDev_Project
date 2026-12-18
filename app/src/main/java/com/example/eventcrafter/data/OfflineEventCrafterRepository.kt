package com.example.eventcrafter.data

import kotlinx.coroutines.flow.Flow

class OfflineEventCrafterRepository(private val eventCrafterDao: EventCrafterDao) : EventCrafterRepository {
    override fun getAllGames(): Flow<List<Game>> = eventCrafterDao.getAllGames()
    override fun getGame(id: Int): Flow<Game?> = eventCrafterDao.getGame(id)
    override suspend fun insertGame(game: Game) = eventCrafterDao.insertGame(game)
    override suspend fun update(game: Game) = eventCrafterDao.update(game)
    override suspend fun delete(game: Game) = eventCrafterDao.delete(game)

    override suspend fun insertEvent(event: Event) = eventCrafterDao.insertEvent(event)
    override suspend fun update(event: Event) = eventCrafterDao.update(event)
    override suspend fun delete(event: Event) = eventCrafterDao.delete(event)
    override fun getAllEvents(): Flow<List<Event>> = eventCrafterDao.getAllEvents()
    override fun getEvent(id: Int): Flow<Event?> = eventCrafterDao.getEvent(id)

    override suspend fun insertEventGame(eventGame: EventGame) = eventCrafterDao.insertEventGame(eventGame)
    override suspend fun updateEventGame(eventGame: EventGame) = eventCrafterDao.updateEventGame(eventGame)
    override suspend fun deleteEventGame(eventGame: EventGame) = eventCrafterDao.deleteEventGame(eventGame)
    override fun getAllEventGames(): Flow<List<EventGame>> = eventCrafterDao.getAllEventGames()
    override fun getEventAndGame(
        gameId: Int,
        eventId: Int
    ): Flow<EventGame?> = eventCrafterDao.getEventAndGame(gameId, eventId)
}