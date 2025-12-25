package com.example.vasyafy.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.vasyafy.data.dao.PlaylistDao
import com.example.vasyafy.data.dao.TrackDao
import com.example.vasyafy.data.dao.UserProfileDao
import com.example.vasyafy.data.entity.PlaylistEntity
import com.example.vasyafy.data.entity.PlaylistTrackEntity
import com.example.vasyafy.data.entity.TrackEntity
import com.example.vasyafy.data.entity.UserProfileEntity
import com.example.vasyafy.data.entity.toEntity
import com.example.vasyafy.data.repo.FakeMusicRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DatabaseProvider {
    @Database(
        entities = [
            TrackEntity::class,
            PlaylistEntity::class,
            PlaylistTrackEntity::class,
            UserProfileEntity::class,
        ],
        version = 5
    )
    abstract class AppDatabase : RoomDatabase() {
        abstract fun userProfileDao(): UserProfileDao
        abstract fun trackDao(): TrackDao
        abstract fun playlistDao(): PlaylistDao
    }
    lateinit var db: AppDatabase

    fun init(context: Context) {
        db = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "vasyafy_db"
        )
            .fallbackToDestructiveMigration()
            .build()

        CoroutineScope(Dispatchers.IO).launch {
            val trackDao = db.trackDao()

            if (trackDao.getCount() == 0) {
                trackDao.insertAll(
                    FakeMusicRepository.tracks.map { it.toEntity() }
                )
            }
        }
    }
}

