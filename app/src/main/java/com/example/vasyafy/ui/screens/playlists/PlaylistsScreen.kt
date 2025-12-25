package com.example.vasyafy.ui.screens.playlists

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.vasyafy.ui.components.CreatePlaylistDialog
import com.example.vasyafy.ui.components.ProfileHeader
import com.example.vasyafy.ui.screens.profile.ProfileViewModel

@Composable
fun PlaylistsScreen(
    navController: NavController,
    profileViewModel: ProfileViewModel,
    playlistsViewModel: PlaylistsViewModel = viewModel()
) {
    val playlists by playlistsViewModel.playlists
        .collectAsState(initial = emptyList())

    var showDialog by remember { mutableStateOf(false) }
    val profile by profileViewModel.profile

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1C1B1B))
            .padding(horizontal = 16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            ProfileHeader(
                name = profile.name,
                email = profile.email,
                avatarRes = profile.avatarRes
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "PUBLIC PLAYLISTS",
                    color = Color(0xFFB3B3B3),
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )

                TextButton(
                    onClick = { showDialog = true },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = Color(0xFF1DB954)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Create",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Create",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            if (showDialog) {
                CreatePlaylistDialog(
                    onDismiss = { showDialog = false },
                    onCreate = { name ->
                        playlistsViewModel.createPlaylist(name)
                        showDialog = false
                    }
                )
            }
        }


        items(playlists) { playlistWithTracks ->

            PlaylistRow(
                playlist = playlistWithTracks,
                onClick = {
                    navController.navigate(
                        "playlist/${playlistWithTracks.playlist.id}"
                    )
                },
                onDelete = {
                    playlistsViewModel.deletePlaylist(
                        playlistWithTracks.playlist.id
                    )
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

