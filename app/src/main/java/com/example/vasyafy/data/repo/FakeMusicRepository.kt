package com.example.vasyafy.data.repo

import com.example.vasyafy.R
import com.example.vasyafy.data.model.Playlist
import com.example.vasyafy.data.model.Track

object FakeMusicRepository {
    val tracks = listOf(
        Track(
            id = 1,
            title = "KETPE",
            artist = "Dasdinlovee",
            duration = "5:25",
            audioResId = R.raw.ketpe,
            logoImg = R.drawable.ketpe
        ),
        Track(
            id = 2,
            title = "Counting stars",
            artist = "One Republic",
            duration = "4:17",
            audioResId = R.raw.counting_stars,
            logoImg = R.drawable.counting_stars
        ),
        Track(
            id = 3,
            title = "Something just like this",
            artist = "The Chainsmokers, Coldplay",
            duration = "4:07",
            audioResId = R.raw.something_just_like_this,
            logoImg = R.drawable.something_just_like_this
        ),
        Track(
            id = 4,
            title = "A Sky Full Of Stars",
            artist = "Coldplay",
            duration = "3:56",
            audioResId = R.raw.a_sky_full_of_stars,
            logoImg = R.drawable.a_sky_full_of_stars
        ),
        Track(
            id = 5,
            title = "Wildest Dreams",
            artist = "Taylor Swift",
            duration = "3:40",
            audioResId = R.raw.wildest_dreams,
            logoImg = R.drawable.wildest_dreams
        ),
        Track(
            id = 6,
            title = "До скорой встречи!",
            artist = "Звери",
            duration = "4:15",
            audioResId = R.raw.do_skoroy,
            logoImg = R.drawable.do_skoroy
        ),
        Track(
            id = 7,
            title = "Ты разбила папину машину",
            artist = "ПОШЛАЯ МОЛЛИ",
            duration = "3:33",
            audioResId = R.raw.pm,
            logoImg = R.drawable.pm
        )
    )

    val playlists = listOf(
        Playlist(
            id = 1,
            name = "My Favorites",
            tracks = tracks
        )
    )
}
