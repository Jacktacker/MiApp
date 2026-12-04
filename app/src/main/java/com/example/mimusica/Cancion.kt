package com.example.mimusica

data class Cancion(
    val id: String,
    val titulo: String,
    val artista: String,
    val genero: String,
    var veces: Int
)