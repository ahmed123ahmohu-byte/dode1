package com.goblin.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "goblin_local_store")

class SecureStorage(private val context: Context) {
    private val chatKey = stringPreferencesKey("chat_history")
    private val userProfileKey = stringPreferencesKey("user_profile")

    val chatHistory: Flow<String> = context.dataStore.data.map { prefs -> prefs[chatKey] ?: "[]" }
    val userProfile: Flow<String> = context.dataStore.data.map { prefs -> prefs[userProfileKey] ?: "{}" }

    suspend fun saveChatHistory(json: String) {
        context.dataStore.edit { prefs ->
            prefs[chatKey] = json
        }
    }

    suspend fun saveUserProfile(json: String) {
        context.dataStore.edit { prefs ->
            prefs[userProfileKey] = json
        }
    }
}
