
package com.sslwireless.rickandmorty.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "user_preferences"
)

class PreferencesManager(
    private val context: Context
) {

    companion object {
        private val THEME_KEY = stringPreferencesKey("theme")
        private val VIEW_TYPE_KEY = stringPreferencesKey("view_type")
    }

    // Read saved theme
    val theme: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[THEME_KEY] ?: "SYSTEM"
    }

    // Read saved view type
    val viewType: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[VIEW_TYPE_KEY] ?: "LIST"
    }

    // Save theme
    suspend fun saveTheme(theme: String) {
        context.dataStore.edit { preferences ->
            preferences[THEME_KEY] = theme
        }
    }

    // Save view type
    suspend fun saveViewType(viewType: String) {
        context.dataStore.edit { preferences ->
            preferences[VIEW_TYPE_KEY] = viewType
        }
    }
}
