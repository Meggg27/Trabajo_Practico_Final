package com.registropropiedades.model

data class Propiedad(
    val id: Long,
    val direccion: String,
    val tipo: String,
    val precio: Double,
    val superficie: Double,
    val habitaciones: Int
)
