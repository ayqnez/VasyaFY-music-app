package com.example.vasyafy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.vasyafy.data.database.DatabaseProvider
import com.example.vasyafy.data.repo.MusicRepository
import com.example.vasyafy.ui.navigation.AppNavigation
import com.example.vasyafy.ui.theme.VasyaFYTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        DatabaseProvider.init(this)
        MusicRepository.init(
            trackDao = DatabaseProvider.db.trackDao(),
            playlistDao = DatabaseProvider.db.playlistDao()
        )
        setContent {
            VasyaFYTheme {
                AppNavigation()
            }
        }
    }
}

