package com.example.vasyafy.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vasyafy.ui.components.EditProfileScreen
import com.example.vasyafy.ui.screens.playlists.PlaylistsScreen
import com.example.vasyafy.ui.screens.home.HomeScreen
import com.example.vasyafy.ui.screens.liked.LikedScreen
import com.example.vasyafy.ui.screens.player.PlayerScreen
import com.example.vasyafy.ui.screens.profile.ProfileScreen
import com.example.vasyafy.ui.screens.playlists.PlaylistScreen
import com.example.vasyafy.ui.screens.profile.ProfileViewModel
import com.example.vasyafy.ui.theme.AppBackground

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val profileViewModel: ProfileViewModel = viewModel()

    Scaffold(
        containerColor = AppBackground,
        topBar = { TopBar { navController.navigate("search") } },
        bottomBar = { BottomBar(navController) }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") { HomeScreen(navController) }
            composable("liked") { LikedScreen(navController) }
            composable("player") { PlayerScreen(navController) }

            composable("playlists") {
                PlaylistsScreen(navController, profileViewModel)
            }

            composable(route = "playlist/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toInt()
                PlaylistScreen(navController, playlistId = id!!)
            }

            composable("profile") {
                ProfileScreen(navController, profileViewModel)
            }

            composable("edit_profile") {
                EditProfileScreen(navController, profileViewModel)
            }
        }
    }
}

