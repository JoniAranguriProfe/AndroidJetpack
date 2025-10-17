package com.example.androidjetpack.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.androidjetpack.data.datasource.local.PeliculasDao
import com.example.androidjetpack.data.entities.PeliculaEntity
import com.example.androidjetpack.data.mapper.toDomain
import com.example.androidjetpack.data.mapper.toEntity
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.domain.repository.PeliculasRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class PeliculasRepositoryImpl(private val peliculasDao: PeliculasDao) :
    PeliculasRepository {
    override fun crearPeliculasFlow(pagingConfig: PagingConfig): Flow<PagingData<Pelicula>> {
        return Pager(pagingConfig) {
            peliculasDao.getPeliculas()
        }.flow.map { pagingData ->
            pagingData.map {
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