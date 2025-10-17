package com.example.androidjetpack.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.domain.repository.PeliculasRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PeliculasViewModel(private val peliculasRepository: PeliculasRepository) : BaseViewModel() {
    private var _peliculas = MutableLiveData<List<Pelicula>>()
    val peliculas: LiveData<List<Pelicula>> = _peliculas
    val peliculasFlow = peliculasRepository.crearPeliculasFlow(PagingConfig(pageSize = 15)).cachedIn(viewModelScope)
/*    fun obtenerPeliculas() {
        _showLoading.value = true
        viewModelScope.launch {
            try {
                peliculasRepository.obtenerPeliculas().also {
                    _peliculas.postValue(it)
                }
            } catch (e: Exception) {
                println(e.printStackTrace())
                _mensaje.postValue("Hubo un error al obtener las peliculas!")
            }
            _showLoading.postValue(false)
        }
    }*/

    fun borrarPelicula(pelicula: Pelicula){
        _showLoading.value = true
        viewModelScope.launch {
            try {
                peliculasRepository.borrarPelicula(pelicula)
            } catch (e: Exception) {
                _mensaje.postValue("Hubo un error al borrar ${pelicula.nombre}!")
            }
            _showLoading.postValue(false)
        }
    }

    fun agregarPelicula(pelicula: Pelicula){
        _showLoading.value = true
        viewModelScope.launch {
            try {
                peliculasRepository.insertarPelicula(pelicula)
            } catch (e: Exception) {
                _mensaje.postValue("Hubo un error al agregar ${pelicula.nombre}!")
            }
            _showLoading.postValue(false)
        }
    }
}