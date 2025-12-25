package com.example.vasyafy.data.repo

import com.example.vasyafy.data.dao.PlaylistDao
import com.example.vasyafy.data.dao.TrackDao
import com.example.vasyafy.data.entity.PlaylistEntity
import com.example.vasyafy.data.entity.PlaylistTrackEntity
import com.example.vasyafy.data.entity.PlaylistWithTracks
import com.example.vasyafy.data.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

object MusicRepository {

    private lateinit var trackDao: TrackDao
    private lateinit var playlistDao: PlaylistDao

    fun init(
        trackDao: TrackDao,
        playlistDao: PlaylistDao
    ) {
        this.trackDao = trackDao
        this.playlistDao = playlistDao
    }

    fun getTracks(): Flow<List<TrackEntity>> =
        trackDao.getAllTracks()

    fun getFavoriteTracks(): Flow<List<TrackEntity>> =
        trackDao.getLikedTracks()

    suspend fun toggleLike(trackId: Int) {
        trackDao.toggleLike(trackId)
    }

    fun getPlaylists(): Flow<List<PlaylistWithTracks>> =
        playlistDao.getPlaylistsWithTracks()

    suspend fun createPlaylist(name: String) {
        playlistDao.createPlaylist(
            PlaylistEntity(name = name)
        )
    }

    suspend fun deletePlaylist(playlistId: Int) {
        playlistDao.deletePlaylist(playlistId)
    }

    suspend fun addTrackToPlaylist(
        playlistId: Int,
        trackId: Int
    ) {
        playlistDao.addTrackToPlaylist(
            PlaylistTrackEntity(
                playlistId = playlistId,
                trackId = trackId
            )
        )
    }

    suspend fun removeTrackFromPlaylist(
        playlistId: Int,
        trackId: Int
    ) {
        playlistDao.removeTrackFromPlaylist(
            playlistId,
            trackId
        )
    }
}
