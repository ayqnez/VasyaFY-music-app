package com.example.vasyafy.ui.screens.profile

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vasyafy.R
import com.example.vasyafy.data.entity.UserProfileEntity
import com.example.vasyafy.data.repo.ProfileRepository
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    val profile = mutableStateOf(
        UserProfileEntity(
            id = 0,
            name = "",
            email = "",
            avatarRes = R.drawable.pik
        )
    )

    init {
        viewModelScope.launch {
            profile.value = ProfileRepository.loadProfile()
        }
    }

    fun saveProfile(name: String, email: String) {
        val updated = profile.value.copy(
            name = name,
            email = email
        )
        profile.value = updated

        viewModelScope.launch {
            ProfileRepository.saveProfile(updated)
        }
    }
    fun loadProfile() {
        viewModelScope.launch {
            profile.value = ProfileRepository.loadProfile()
        }
    }

}
