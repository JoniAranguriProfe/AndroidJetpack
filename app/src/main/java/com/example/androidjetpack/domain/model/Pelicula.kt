package com.example.androidjetpack.domain.model

import android.os.Parcelable
import androidx.recyclerview.widget.DiffUtil.ItemCallback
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

    companion object {
        val diffCallback = object : ItemCallback<Pelicula>() {
            override fun areContentsTheSame(oldItem: Pelicula, newItem: Pelicula) =
                oldItem.identificador == newItem.identificador

            override fun areItemsTheSame(oldItem: Pelicula, newItem: Pelicula) = oldItem == newItem
        }
    }
}
