package com.example.proyectoprueba.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.proyectoprueba.data.UserPreferences
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ReviewViewModel(
    private val state: SavedStateHandle,
    private val prefs: UserPreferences
) : ViewModel() {

    //  Rating (solo rotación)
    var rating = state.getStateFlow("rating", 0f)

    fun updateRating(value: Float) {
        state["rating"] = value
    }

    //  Comentario (rotación + process death)
    var comment = state.getStateFlow("comment", "")

    fun updateComment(text: String) {
        state["comment"] = text
    }
    //  Borrador (DataStore)
    val draft = prefs.draftContent

    fun saveDraft() {
        viewModelScope.launch {
            prefs.saveDraft(comment.value)
        }
    }
}