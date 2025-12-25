package com.example.vasyafy.ui.screens.playlists

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vasyafy.data.entity.PlaylistWithTracks
import com.example.vasyafy.data.repo.MusicRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class PlaylistsViewModel : ViewModel() {

    val playlists: Flow<List<PlaylistWithTracks>> =
        MusicRepository.getPlaylists()

    fun toggleLike(trackId: Int) {
        viewModelScope.launch {
            MusicRepository.toggleLike(trackId)
        }
    }

    fun createPlaylist(name: String) {
        viewModelScope.launch {
            MusicRepository.createPlaylist(name)
        }
    }

    fun deletePlaylist(playlistId: Int) {
        viewModelScope.launch {
            MusicRepository.deletePlaylist(playlistId)
        }
    }

    fun removeTrackFromPlaylist(
        playlistId: Int,
        trackId: Int
    ) {
        viewModelScope.launch {
            MusicRepository.removeTrackFromPlaylist(
                playlistId = playlistId,
                trackId = trackId
            )
        }
    }
}

