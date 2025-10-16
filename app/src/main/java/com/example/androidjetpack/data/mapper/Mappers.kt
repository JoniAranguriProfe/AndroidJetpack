package com.example.androidjetpack.data.mapper

import com.example.androidjetpack.data.entities.PeliculaEntity
import com.example.androidjetpack.domain.model.Pelicula

fun PeliculaEntity.toDomain() = Pelicula(
    identificador = id!!,
    nombre = name,
    descripcion = description,
    genero = genre,
    anio = year,
    idioma = language,
    calificacion = rating,
    imagen = image
)

fun Pelicula.toEntity() = PeliculaEntity(
    id = identificador,
    name = nombre,
    description = descripcion,
    genre = genero,
    year = anio,
    language = idioma,
    rating = calificacion,
    image = imagen
)

