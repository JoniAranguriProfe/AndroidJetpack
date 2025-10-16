package com.example.androidjetpack.domain.repository

import com.example.androidjetpack.domain.model.Pelicula

interface PeliculasRepository {
    suspend fun obtenerPeliculas(): List<Pelicula>

    suspend fun insertarPelicula(pelicula: Pelicula)

    suspend fun borrarPelicula(pelicula: Pelicula)
}