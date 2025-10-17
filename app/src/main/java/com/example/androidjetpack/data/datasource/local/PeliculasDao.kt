package com.example.androidjetpack.data.datasource.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.androidjetpack.data.entities.PELICULA_TABLE_NAME
import com.example.androidjetpack.data.entities.PeliculaEntity

@Dao
interface PeliculasDao {
    @Query("SELECT * FROM $PELICULA_TABLE_NAME")
    fun  getPeliculas(): PagingSource<Int, PeliculaEntity>

    @Insert
    fun addPelicula(pelicula: PeliculaEntity)

    @Delete
    fun deletePelicula(pelicula: PeliculaEntity)
}