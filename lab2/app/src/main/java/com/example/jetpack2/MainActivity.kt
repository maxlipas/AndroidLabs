package com.example.jetpack2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.jetpack2.ui.Cream
import com.example.jetpack2.ui.DetailScreen
import com.example.jetpack2.ui.HomeScreen
import com.example.jetpack2.ui.MutedBrown
import com.example.jetpack2.ui.PetOrange
import com.example.jetpack2.ui.SearchScreen
import com.example.jetpack2.ui.theme.JetPack2Theme

private enum class Screen { Home, Search, Pet }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
        )
        setContent {
            JetPack2Theme {
                var screen by rememberSaveable { mutableStateOf(Screen.Home) }

                Scaffold(
                    containerColor = Cream,
                    bottomBar = {
                        NavigationBar(containerColor = Cream) {
                            NavigationBarItem(
                                selected = screen == Screen.Home,
                                onClick = { screen = Screen.Home },
                                icon = { Icon(Icons.Rounded.Home, contentDescription = null) },
                                label = { Text("Home") },
                                colors = navItemColors()
                            )
                            NavigationBarItem(
                                selected = screen == Screen.Search,
                                onClick = { screen = Screen.Search },
                                icon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                                label = { Text("Search") },
                                colors = navItemColors()
                            )
                            NavigationBarItem(
                                selected = screen == Screen.Pet,
                                onClick = { screen = Screen.Pet },
                                icon = { Icon(Icons.Rounded.Pets, contentDescription = null) },
                                label = { Text("Pet") },
                                colors = navItemColors()
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (screen) {
                            Screen.Home -> HomeScreen(
                                onPetClick = { screen = Screen.Pet }
                            )
                            Screen.Search -> SearchScreen()
                            Screen.Pet -> DetailScreen(onBack = { screen = Screen.Home })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun navItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = Color.White,
    selectedTextColor = PetOrange,
    indicatorColor = PetOrange,
    unselectedIconColor = MutedBrown,
    unselectedTextColor = MutedBrown
)
