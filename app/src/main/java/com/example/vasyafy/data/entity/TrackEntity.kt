package com.example.vasyafy.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.vasyafy.data.model.Track

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val artist: String,
    val duration: String,
    val isLiked: Boolean,
    val audioResId: Int,
    val logoImg: Int
)

fun Track.toEntity(): TrackEntity {
    return TrackEntity(
        id = id,
        title = title,
        artist = artist,
        duration = duration,
        isLiked = false,
        audioResId = audioResId,
        logoImg = logoImg
    )
}
