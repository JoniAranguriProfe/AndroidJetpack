package com.example.androidjetpack.domain.repository

import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.androidjetpack.domain.model.Pelicula
import kotlinx.coroutines.flow.Flow

interface PeliculasRepository {
    fun crearPeliculasFlow(pagingConfig: PagingConfig): Flow<PagingData<Pelicula>>

    suspend fun insertarPelicula(pelicula: Pelicula)

    suspend fun borrarPelicula(pelicula: Pelicula)
}