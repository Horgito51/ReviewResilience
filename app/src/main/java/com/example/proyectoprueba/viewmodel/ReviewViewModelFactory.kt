package com.example.proyectoprueba.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.SavedStateHandle
import com.example.proyectoprueba.data.UserPreferences

class ReviewViewModelFactory(
    private val prefs: UserPreferences
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReviewViewModel::class.java)) {
            return ReviewViewModel(
                SavedStateHandle(),
                prefs
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}