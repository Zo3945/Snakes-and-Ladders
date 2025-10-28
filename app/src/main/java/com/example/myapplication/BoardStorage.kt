package com.example.myapplication

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "boards")
private val BOARDS_KEY = stringSetPreferencesKey("saved_boards")

object BoardStorage {

    fun loadBoards(context: Context): Flow<List<String>> {
        return context.dataStore.data.map { preferences ->
            preferences[BOARDS_KEY]?.toList() ?: emptyList()
        }
    }

    suspend fun saveBoards(context: Context, boards: List<String>) {
        context.dataStore.edit { preferences ->
            preferences[BOARDS_KEY] = boards.toSet()
        }
    }
}

