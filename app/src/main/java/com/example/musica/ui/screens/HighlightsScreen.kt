package com.example.musica.ui.screens

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import com.example.musica.ui.viewmodel.HomeVewModel
import com.example.musica.ui.viewmodel.UIState
import com.example.musica.ui.components.SongCard
import org.koin.androidx.compose.koinViewModel


@Composable
fun HighlightsScreen (
    onSongClick: (String) -> Unit,
    viewModel: HomeVewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    when (state) {
        is UIState.Loading -> Text("Cargando...")
        is UIState.Success -> {
            val favorites = (state as UIState.Success).songs.filter { it.isFavorite }

            if (favorites.isEmpty()) {
                Text("No hay favoritos")
            } else {
                Column {
                    favorites.forEach { song ->
                        SongCard(
                            song = song,
                            onSongClick = { onSongClick(song.id) },
                            onFavoriteClick = { id -> viewModel.toggleFavorite(id) }
                        )
                    }
                }
            }
        }
    }
}