package com.example.androidjetpack.domain.repository

import com.example.androidjetpack.data.Pelicula

interface PeliculasRepository {
    suspend fun obtenerPeliculas(): List<Pelicula>
}