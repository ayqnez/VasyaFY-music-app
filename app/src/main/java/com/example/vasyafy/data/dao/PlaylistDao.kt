package com.example.vasyafy.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.vasyafy.data.entity.PlaylistEntity
import com.example.vasyafy.data.entity.PlaylistTrackEntity
import com.example.vasyafy.data.entity.PlaylistWithTracks
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaylistDao {

    @Insert
    suspend fun createPlaylist(playlist: PlaylistEntity)

    @Transaction
    @Query("SELECT * FROM playlists")
    fun getPlaylistsWithTracks(): Flow<List<PlaylistWithTracks>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addTrackToPlaylist(crossRef: PlaylistTrackEntity)

    @Query("""
        DELETE FROM playlist_tracks 
        WHERE playlistId = :playlistId AND trackId = :trackId
    """)
    suspend fun removeTrackFromPlaylist(playlistId: Int, trackId: Int)

    @Query("DELETE FROM playlists WHERE id = :playlistId")
    suspend fun deletePlaylist(playlistId: Int)
}

