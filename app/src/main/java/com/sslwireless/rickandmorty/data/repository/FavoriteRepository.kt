
package com.sslwireless.rickandmorty.data.repository

import com.sslwireless.rickandmorty.data.local.dao.CharacterDao
import com.sslwireless.rickandmorty.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

class FavoriteRepository(
    private val characterDao: CharacterDao
) {

    // Save character as favorite
    suspend fun addFavorite(character: CharacterEntity) {
        characterDao.insertCharacter(character)
    }

    // Remove character from favorites
    suspend fun removeFavorite(character: CharacterEntity) {
        characterDao.deleteCharacter(character)
    }

    // Get all favorite characters
    fun getAllFavorites(): Flow<List<CharacterEntity>> {
        return characterDao.getAllFavorites()
    }

    // Check whether character is favorite
    fun isFavorite(characterId: Int): Flow<Boolean> {
        return characterDao.isFavorite(characterId)
    }

    // Get a specific favorite character
    suspend fun getFavoriteById(characterId: Int): CharacterEntity? {
        return characterDao.getFavoriteById(characterId)
    }
}
