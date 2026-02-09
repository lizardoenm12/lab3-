package com.example.musica.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PlayerScreen(songId: String) {
    Text(text = "Player - Song ID: $songId")
}