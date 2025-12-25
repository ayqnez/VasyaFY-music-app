package com.example.vasyafy.ui.screens.liked

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.vasyafy.data.entity.TrackEntity
import com.example.vasyafy.data.repo.PlayerRepository
import com.example.vasyafy.ui.components.AddToPlaylistSheet
import com.example.vasyafy.ui.components.TrackItem

@Composable
fun LikedScreen(
    navController: NavController,
    viewModel: LikedViewModel = viewModel()
) {
    val likedTracks by viewModel.likedTracks
        .collectAsState(initial = emptyList())

    val playlists by viewModel.playlists
        .collectAsState(initial = emptyList())

    val context = LocalContext.current
    var selectedTrack by remember { mutableStateOf<TrackEntity?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1C1B1B))
            .padding(horizontal = 16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                contentAlignment = Alignment.Center
            ) {

                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                Text(
                    text = "Liked Songs",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
        if (likedTracks.isNotEmpty()) {
            item {
                Button(
                    onClick = {
                        PlayerRepository.playAll(context, likedTracks)
                        navController.navigate("player")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1DB954)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Play All",
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Play All",
                        color = Color.Black,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
        if (likedTracks.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = Color(0xFFB3B3B3),
                            modifier = Modifier.size(48.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "No liked songs yet",
                            color = Color.White,
                            fontSize = 16.sp
                        )

                        Text(
                            text = "Tap the heart to add songs",
                            color = Color(0xFFB3B3B3),
                            fontSize = 13.sp
                        )
                    }
                }
            }
        } else {
            items(likedTracks) { track ->
                TrackItem(
                    track = track,
                    onLikeClick = {
                        viewModel.toggleLike(track.id)
                    },
                    onPlayClick = {
                        PlayerRepository.play(context, track, likedTracks)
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
