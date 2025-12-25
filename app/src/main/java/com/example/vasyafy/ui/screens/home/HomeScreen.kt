package com.example.vasyafy.ui.screens.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.vasyafy.data.entity.TrackEntity
import com.example.vasyafy.data.repo.PlayerRepository
import com.example.vasyafy.ui.components.AddToPlaylistSheet
import com.example.vasyafy.ui.components.AlbumBanner
import com.example.vasyafy.ui.components.TrackItem

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
    val tracks by viewModel.tracks.collectAsState(initial = emptyList())
    val playlists by viewModel.playlists.collectAsState(initial = emptyList())

    val context = LocalContext.current
    var selectedTrack by remember { mutableStateOf<TrackEntity?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            AlbumBanner()
            Spacer(modifier = Modifier.height(24.dp))
        }

        items(tracks) { track ->
            TrackItem(
                track = track,
                onLikeClick = {
                    viewModel.toggleLike(track.id)
                },
                onPlayClick = {
                    PlayerRepository.play(context, track, tracks)
                    navController.navigate("player")
                },
                onAddToPlaylist = {
                    selectedTrack = it
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }

    if (selectedTrack != null) {
        AddToPlaylistSheet(
            playlists = playlists.map { it.playlist },
            onSelect = { playlist ->
                viewModel.addTrackToPlaylist(
                    playlistId = playlist.id,
                    trackId = selectedTrack!!.id
                )
                selectedTrack = null
            },
            onDismiss = {
                selectedTrack = null
            }
        )
    }
}



