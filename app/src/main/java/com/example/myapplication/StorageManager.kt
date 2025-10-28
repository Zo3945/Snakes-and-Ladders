package com.example.myapplication

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonConfiguration

class StorageManager(private val context: Context) {
    companion object {
        private val BOARDS_KEY = stringPreferencesKey("saved_boards")
        private val json = Json { ignoreUnknownKeys = true }
    }

    suspend fun saveBoards(boards: List<Board>) {
        context.dataStore.edit { preferences ->
            val serialized = json.encodeToString(boards)
            preferences[BOARDS_KEY] = serialized
        }
    }

    fun loadBoards(): Flow<List<Board>> {
        return context.dataStore.data.map { preferences ->
            val raw = preferences[BOARDS_KEY]
            if (raw != null) {
                try {
                    json.decodeFromString(raw)
                } catch (e: Exception) {
                    emptyList()
                }
            } else {
                emptyList()
            }
        }
    }
}
