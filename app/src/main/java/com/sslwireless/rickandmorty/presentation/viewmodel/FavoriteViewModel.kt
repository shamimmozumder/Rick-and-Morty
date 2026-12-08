
package com.sslwireless.rickandmorty.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sslwireless.rickandmorty.data.local.entity.CharacterEntity
import com.sslwireless.rickandmorty.data.mapper.toCharacterEntity
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.data.repository.FavoriteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    // Observe all favorite characters
    val favorites = favoriteRepository.getAllFavorites().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Add character to favorites
    fun addFavorite(character: CharacterEntity) {
        viewModelScope.launch {
            favoriteRepository.addFavorite(character)
        }
    }

    // Remove character from favorites
    fun removeFavorite(character: CharacterEntity) {
        viewModelScope.launch {
            favoriteRepository.removeFavorite(character)
        }
    }

    // Toggle favorite status
    fun toggleFavorite(character: CharacterDto) {
        viewModelScope.launch {

            val existingCharacter =
                favoriteRepository.getFavoriteById(character.id)

            if (existingCharacter != null) {

                favoriteRepository.removeFavorite(existingCharacter)

            } else {

                favoriteRepository.addFavorite(
                    character.toCharacterEntity()
                )
            }
        }
    }

    // Check whether a character is favorite
    fun isFavorite(characterId: Int) =
        favoriteRepository.isFavorite(characterId)
}
