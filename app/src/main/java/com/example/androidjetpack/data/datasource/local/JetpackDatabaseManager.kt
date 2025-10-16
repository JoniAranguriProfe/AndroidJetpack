package com.example.androidjetpack.data.datasource.local

import android.content.Context
import androidx.room.Room

object JetpackDatabaseManager {
    private var database: JetpackDatabase? = null

    fun getInstance(context: Context): JetpackDatabase {
        return database ?: Room.databaseBuilder(
            context.applicationContext,
            JetpackDatabase::class.java,
            DATABASE_NAME
        ).build()
    }
}