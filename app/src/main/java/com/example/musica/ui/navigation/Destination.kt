package com.example.musica.ui.navigation

object Routes {
    const val HOME = "home"
    const val HIGHLIGHTS = "highlights"
    const val PLAYER = "player/{songId}"

    fun player(songId: String) = "player/$songId"
}