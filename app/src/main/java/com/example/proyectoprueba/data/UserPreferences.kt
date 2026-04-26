package com.example.proyectoprueba.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "review_prefs")

class UserPreferences(private val context: Context) {

    private val DRAFT_KEY = stringPreferencesKey("draft_content")

    val draftContent: Flow<String> = context.dataStore.data
        .map { prefs ->
            prefs[DRAFT_KEY] ?: ""
        }

    suspend fun saveDraft(text: String) {
        context.dataStore.edit { prefs ->
            prefs[DRAFT_KEY] = text
        }
    }
}