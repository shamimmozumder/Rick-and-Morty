
package com.sslwireless.rickandmorty.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sslwireless.rickandmorty.data.preferences.PreferencesManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val preferencesManager: PreferencesManager//constructor injection
) : ViewModel() {

    // Observe saved theme
    val theme = preferencesManager.theme.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = "SYSTEM"
    )

    // Observe saved view type
    val viewType = preferencesManager.viewType.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = "LIST"
    )

    // Update theme
    fun updateTheme(theme: String) {
        viewModelScope.launch {
            preferencesManager.saveTheme(theme)
        }
    }

    // Update view type
    fun updateViewType(viewType: String) {
        viewModelScope.launch {
            preferencesManager.saveViewType(viewType)
        }
    }
}
