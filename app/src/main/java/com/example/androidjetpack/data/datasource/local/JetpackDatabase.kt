package com.example.androidjetpack.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.androidjetpack.data.entities.PeliculaEntity


@Database(entities = [PeliculaEntity::class], version = DATABASE_VERSION)
abstract class JetpackDatabase : RoomDatabase(){
    abstract fun peliculasDao(): PeliculasDao
}

const val DATABASE_VERSION = 1
const val DATABASE_NAME = "JETPACK_DATABASE"