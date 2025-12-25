package com.example.vasyafy.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

val bottomNavItems = listOf(
    BottomNavItem("home", Icons.Filled.Home, "Home"),
    BottomNavItem("liked", Icons.Filled.Favorite, "Liked"),
    BottomNavItem("player", Icons.Filled.PlayArrow, "Player"),
    BottomNavItem("playlists", Icons.Filled.LibraryMusic, "Playlists"),
    BottomNavItem("profile", Icons.Filled.Person, "Profile")
)
