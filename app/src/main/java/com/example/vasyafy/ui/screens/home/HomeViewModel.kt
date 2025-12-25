package com.example.vasyafy.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vasyafy.data.repo.MusicRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    val tracks = MusicRepository.getTracks()
    val playlists = MusicRepository.getPlaylists()

    fun toggleLike(trackId: Int) {
        viewModelScope.launch {
            MusicRepository.toggleLike(trackId)
        }
    }

    fun addTrackToPlaylist(
        playlistId: Int,
        trackId: Int
    ) {
        viewModelScope.launch {
            MusicRepository.addTrackToPlaylist(
                playlistId = playlistId,
                trackId = trackId
            )
        }
    }
}

