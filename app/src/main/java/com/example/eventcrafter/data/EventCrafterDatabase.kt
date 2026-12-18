package com.example.eventcrafter.data

import androidx.room.Database
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Room

@Database(entities = [Game::class, Event::class, EventGame::class], version = 1, exportSchema = false)
abstract class EventCrafterDatabase : RoomDatabase() {

    abstract fun eventCrafterDao(): EventCrafterDao

    companion object {
        @Volatile
        private var Instance: EventCrafterDatabase? = null

            fun getDatabase(context: Context): EventCrafterDatabase {
                return Instance ?: synchronized(this) {
                    Instance?: Room.databaseBuilder(context.applicationContext, EventCrafterDatabase::class.java, "EventCrafter_database")
                        .build()
                        .also { Instance = it }

            }
        }
    }
}

