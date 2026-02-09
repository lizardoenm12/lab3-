package com.example.musica.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.musica.data.repository.FuenteDeDatos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class HomeVewModel (
    private val repository: FuenteDeDatos
) : ViewModel() {

    private val _uiState = MutableStateFlow<UIState>(UIState.Loading)
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()

    init {
        loadSongs()
    }

    private fun loadSongs() {
        _uiState.value = UIState.Success(repository.getSongs())
    }

    fun toggleFavorite(id: String) {
        val updated = repository.toggleFavorite(id)
        _uiState.value = UIState.Success(updated)
    }
}