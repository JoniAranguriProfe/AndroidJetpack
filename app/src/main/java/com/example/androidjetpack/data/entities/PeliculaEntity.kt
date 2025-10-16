package com.example.androidjetpack.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = PELICULA_TABLE_NAME)
data class PeliculaEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = COLUMN_NAME_ID)
    val id: Int?,
    @ColumnInfo(name = COLUMN_NAME_NAME)
    val name: String,
    @ColumnInfo(name = COLUMN_NAME_DESCRIPTION)
    val description: String,
    @ColumnInfo(name = COLUMN_NAME_GENRE)
    val genre: String,
    @ColumnInfo(name = COLUMN_NAME_YEAR)
    val year: Int,
    @ColumnInfo(name = COLUMN_NAME_LANGUAGE)
    val language: String,
    @ColumnInfo(name = COLUMN_NAME_RATING)
    val rating: String,
    @ColumnInfo(name = COLUMN_NAME_IMAGE)
    val image: String
)

const val PELICULA_TABLE_NAME = "movie"
const val COLUMN_NAME_ID = "id"
const val COLUMN_NAME_NAME = "name"
const val COLUMN_NAME_DESCRIPTION = "description"
const val COLUMN_NAME_GENRE = "genre"
const val COLUMN_NAME_YEAR = "year"
const val COLUMN_NAME_LANGUAGE = "language"
const val COLUMN_NAME_RATING = "rating"
const val COLUMN_NAME_IMAGE = "image"
