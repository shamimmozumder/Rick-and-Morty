
package com.sslwireless.rickandmorty.data.repository

import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.remote.CharacterResponse

class CharacterRepository(
    private val apiService: CharacterApiService
) {

    suspend fun getCharacters(page: Int): CharacterResponse {
        return apiService.getCharacters(page)
    }

    suspend fun searchCharacters(
        name: String,
        page: Int
    ): CharacterResponse {
        return apiService.searchCharacters(name, page)
    }
}
