package com.example.androidjetpack.data.repository

import com.example.androidjetpack.data.Pelicula
import com.example.androidjetpack.domain.repository.PeliculasRepository
import com.example.androidjetpack.providers.PeliculasProvider

class PeliculasRepositoryImpl(private val peliculasProvider: PeliculasProvider) :
    PeliculasRepository {
    override suspend fun obtenerPeliculas(): List<Pelicula> {
        return peliculasProvider.getPeliculas()
    }
}