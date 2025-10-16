package com.example.androidjetpack.domain.model

import android.os.Parcelable
import com.example.androidjetpack.data.entities.PeliculaEntity
import kotlinx.android.parcel.Parcelize

@Parcelize
class Pelicula(
    val identificador: Int?,
    val nombre: String,
    val descripcion: String,
    val genero: String,
    val anio: Int,
    val idioma: String,
    val calificacion: String,
    val imagen: String
) : Parcelable {
    fun getCalificacionFormateada(): String {
        return "$calificacion/10"
    }
}
