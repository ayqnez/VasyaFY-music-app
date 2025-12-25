package com.example.vasyafy.data.model

data class Track(
    val id: Int,
    val title: String,
    val artist: String,
    val duration: String,
    val isLiked: Boolean = false,
    val audioResId: Int,
    val logoImg: Int
)
