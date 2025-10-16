package com.example.androidjetpack.data.repository

import com.example.androidjetpack.data.datasource.local.PeliculasDao
import com.example.androidjetpack.data.mapper.toDomain
import com.example.androidjetpack.data.mapper.toEntity
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.domain.repository.PeliculasRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PeliculasRepositoryImpl(private val peliculasDao: PeliculasDao) :
    PeliculasRepository {
    override suspend fun obtenerPeliculas(): List<Pelicula> {
        return withContext(Dispatchers.IO) {
            peliculasDao.getPeliculas().map {
                it.toDomain()
            }
        }
    }

    override suspend fun insertarPelicula(pelicula: Pelicula) {
        withContext(Dispatchers.IO) {
            peliculasDao.addPelicula(pelicula.toEntity())
        }
    }

    override suspend fun borrarPelicula(pelicula: Pelicula) {
        withContext(Dispatchers.IO) {
            peliculasDao.deletePelicula(pelicula.toEntity())
        }
    }
}