package com.example.musica.ui.viewmodel
import com.example.musica.data.model.Song
sealed class UIState {
    object Loading : UIState()
    data class Success(val songs: List<Song>) : UIState()
}