package com.example.androidjetpack.data.repository

import com.example.androidjetpack.data.Pelicula
import com.example.androidjetpack.domain.repository.PeliculasRepository
import com.example.androidjetpack.providers.PeliculasProvider
import io.reactivex.Single

class PeliculasRepositoryImpl(private val peliculasProvider: PeliculasProvider) :
    PeliculasRepository {
    override fun obtenerPeliculas(): Single<List<Pelicula>> {
        return peliculasProvider.getPeliculas()
    }
}