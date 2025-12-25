package com.example.vasyafy.data.repo

import com.example.vasyafy.R
import com.example.vasyafy.data.database.DatabaseProvider
import com.example.vasyafy.data.entity.UserProfileEntity

object ProfileRepository {

    private val dao
        get() = DatabaseProvider.db.userProfileDao()

    suspend fun loadProfile(): UserProfileEntity {
        return dao.getProfile()
            ?: UserProfileEntity(
                id = 0,
                name = "Vasya",
                email = "vasya@gmail.com",
                avatarRes = R.drawable.pik
            )
    }

    suspend fun saveProfile(profile: UserProfileEntity) {
        dao.saveProfile(profile)
    }
}
