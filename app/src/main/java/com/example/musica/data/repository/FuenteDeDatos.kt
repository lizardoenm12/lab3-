package com.example.musica.data.repository

import com.example.musica.data.model.Song

class FuenteDeDatos {
    private val songs = mutableListOf(
        Song("1", "Bohemian Rhapsody", "Queen"),
        Song("2", "Imagine", "John Lennon"),
        Song("3", "Hotel California", "Eagles")
    )

    fun getSongs(): List<Song> = songs.toList()

    fun toggleFavorite(id: String): List<Song> {
        val index = songs.indexOfFirst { it.id == id }
        if (index != -1) {
            val song = songs[index]
            songs[index] = song.copy(isFavorite = !song.isFavorite)
        }
        return songs.toList()
    }
}