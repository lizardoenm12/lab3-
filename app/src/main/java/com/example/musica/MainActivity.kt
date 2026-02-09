package com.example.musica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.*
import com.example.musica.ui.navigation.Routes
import com.example.musica.ui.screens.HighlightsScreen
import com.example.musica.ui.screens.HomeScreen
import com.example.musica.ui.screens.PlayerScreen
import androidx.compose.foundation.layout.padding


class MainActivity : ComponentActivity()  {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val backStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = backStackEntry?.destination

            Scaffold(
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(
                            selected = currentDestination?.hierarchy?.any { it.route == Routes.HOME } == true,
                            onClick = {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(Routes.HOME) { inclusive = true }
                                    launchSingleTop = true
                                }
                            },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                            label = { Text("Home") }
                        )

                        NavigationBarItem(
                            selected = currentDestination?.hierarchy?.any { it.route == Routes.HIGHLIGHTS } == true,
                            onClick = {
                                navController.navigate(Routes.HIGHLIGHTS) {
                                    popUpTo(Routes.HOME)
                                    launchSingleTop = true
                                }
                            },
                            icon = { Icon(Icons.Default.Star, contentDescription = "Highlights") },
                            label = { Text("Highlights") }
                        )
                    }
                }
            ) { padding ->
                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    modifier = Modifier.padding(padding)
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            onSongClick = { id ->
                                navController.navigate(Routes.player(id))
                            }
                        )
                    }

                    composable(Routes.HIGHLIGHTS) {
                        HighlightsScreen(
                            onSongClick = { id ->
                                navController.navigate(Routes.player(id))
                            }
                        )
                    }

                    composable(Routes.PLAYER) { entry ->
                        val songId = entry.arguments?.getString("songId") ?: ""
                        PlayerScreen(songId = songId)
                    }
                }
            }
        }
    }
}