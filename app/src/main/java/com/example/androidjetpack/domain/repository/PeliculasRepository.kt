package com.example.androidjetpack.domain.repository

import com.example.androidjetpack.data.Pelicula
import io.reactivex.Single

interface PeliculasRepository {
    fun obtenerPeliculas(): Single<List<Pelicula>>
}