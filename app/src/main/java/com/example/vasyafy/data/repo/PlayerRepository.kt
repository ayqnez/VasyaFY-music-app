package com.example.vasyafy.data.repo

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.runtime.mutableStateOf
import com.example.vasyafy.data.entity.TrackEntity

object PlayerRepository {

    private var mediaPlayer: MediaPlayer? = null

    private var currentPlaylist: List<TrackEntity> = emptyList()
    private var currentIndex: Int = -1

    private val _currentTrack = mutableStateOf<TrackEntity?>(null)
    val currentTrack = _currentTrack

    fun play(
        context: Context,
        track: TrackEntity,
        tracks: List<TrackEntity>? = null
    ) {
        stop()

        if (tracks != null) {
            currentPlaylist = tracks
            currentIndex = tracks.indexOfFirst { it.id == track.id }
        }

        _currentTrack.value = track
        mediaPlayer = MediaPlayer.create(context, track.audioResId)
        mediaPlayer?.start()
    }

    fun playAll(context: Context, tracks: List<TrackEntity>) {
        if (tracks.isEmpty()) return
        play(context, tracks.first(), tracks)
    }

    fun playNext(context: Context) {
        if (currentPlaylist.isEmpty()) return
        if (currentIndex + 1 >= currentPlaylist.size) return

        currentIndex++
        play(context, currentPlaylist[currentIndex], currentPlaylist)
    }

    fun playPrevious(context: Context) {
        if (currentPlaylist.isEmpty()) return
        if (currentIndex - 1 < 0) return

        currentIndex--
        play(context, currentPlaylist[currentIndex], currentPlaylist)
    }

    fun togglePlayPause() {
        mediaPlayer?.let {
            if (it.isPlaying) it.pause() else it.start()
        }
    }

    fun isPlaying(): Boolean =
        mediaPlayer?.isPlaying == true

    fun stop() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
