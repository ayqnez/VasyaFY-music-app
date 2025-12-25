package com.example.vasyafy.ui.screens.player

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.vasyafy.data.repo.PlayerRepository

class PlayerViewModel : ViewModel() {

    val currentTrack = PlayerRepository.currentTrack
    val isPlaying = mutableStateOf(PlayerRepository.isPlaying())

    fun togglePlayPause() {
        PlayerRepository.togglePlayPause()
        isPlaying.value = PlayerRepository.isPlaying()
    }

    fun playNext(context: Context) {
        PlayerRepository.playNext(context)
        isPlaying.value = PlayerRepository.isPlaying()
    }

    fun playPrevious(context: Context) {
        PlayerRepository.playPrevious(context)
        isPlaying.value = PlayerRepository.isPlaying()
    }
}


