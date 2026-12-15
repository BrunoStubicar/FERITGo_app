
package com.example.feritgo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feritgo.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FERITGoApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FERITGoApp() {

    var darkMode by rememberSaveable {
        mutableStateOf(false)
    }

    var selectedScreen by rememberSaveable {
        mutableStateOf(0)
    }

    val reservations = remember {
        mutableStateListOf<Int>()
    }

    MaterialTheme(
        colorScheme = if (darkMode) {
            darkColorScheme()
        } else {
            lightColorScheme()
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("FERITGo ✈️") },
                    actions = {
                        IconButton(
                            onClick = { darkMode = !darkMode }
                        ) {
                            Icon(
                                if (darkMode)
                                    Icons.Default.LightMode
                                else
                                    Icons.Default.DarkMode,
                                contentDescription = "Promijeni temu"
                            )
                        }
                    }
                )
            },

            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = selectedScreen == 0,
                        onClick = { selectedScreen = 0 },
                        icon = {
                            Icon(Icons.Default.Home, contentDescription = null)
                        },
                        label = { Text("Početna") }
                    )

                    NavigationBarItem(
                        selected = selectedScreen == 1,
                        onClick = { selectedScreen = 1 },
                        icon = {
                            Icon(Icons.Default.Flight, contentDescription = null)
                        },
                        label = { Text("Putovanja") }
                    )

                    NavigationBarItem(
                        selected = selectedScreen == 2,
                        onClick = { selectedScreen = 2 },
                        icon = {
                            Icon(Icons.Default.Person, contentDescription = null)
                        },
                        label = { Text("Profil") }
                    )
                }
            }
        ) { padding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Crossfade(
                    targetState = selectedScreen,
                    animationSpec = tween(350),
                    label = "screenAnimation"
                ) { screen ->

                    when (screen) {
                        0 -> HomeScreen(
                            onTripClick = {
                                selectedScreen = 1
                            }
                        )

                        1 -> TripsScreen(
                            reservations = reservations,
                            onReserve = {
                                reservations.add(it)
                            }
                        )

                        2 -> ProfileScreen(
                            reservations = reservations,
                            onCancel = {
                                reservations.remove(it)
                            }
                        )
                    }
                }
            }
        }
    }
}