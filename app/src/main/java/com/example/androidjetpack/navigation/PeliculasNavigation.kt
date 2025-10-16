package com.example.androidjetpack.navigation

import com.example.androidjetpack.domain.model.Pelicula

interface PeliculasNavigation {
    fun navigateToPeliculas()
    fun navigateToDetallesPelicula(pelicula: Pelicula)
    fun navigateToCrearPelicula()
}