package com.example.androidjetpack.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.androidjetpack.data.Pelicula
import com.example.androidjetpack.domain.repository.PeliculasRepository
import kotlinx.coroutines.launch

class PeliculasViewModel(private val peliculasRepository: PeliculasRepository) : BaseViewModel() {
    private var _peliculas = MutableLiveData<List<Pelicula>>()
    val peliculas: LiveData<List<Pelicula>> = _peliculas

     fun obtenerPeliculas() {
        _showLoading.value = true
        viewModelScope.launch {
            try {
                peliculasRepository.obtenerPeliculas().map {
                    _peliculas.postValue(it)
                }
            } catch (e: Exception) {
                _mensaje.postValue("Hubo un error al obtener las peliculas!")
            }
            _showLoading.postValue(false)
        }
    }
}