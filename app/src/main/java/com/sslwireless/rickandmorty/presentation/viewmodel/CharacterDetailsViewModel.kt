
package com.sslwireless.rickandmorty.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterDetailsViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    private val _character = MutableStateFlow<CharacterDto?>(null)
    val character: StateFlow<CharacterDto?> = _character.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadCharacterDetails(characterId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _character.value =
                    characterRepository.getCharacterDetails(characterId)
            } catch (exception: Exception) {
                _error.value =
                    exception.message ?: "Something went wrong"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
