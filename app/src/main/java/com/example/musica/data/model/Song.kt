package com.example.musica.data.model

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val isFavorite: Boolean = false
)