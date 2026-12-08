
package com.sslwireless.rickandmorty.data.repository

import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.remote.CharacterResponse
import retrofit2.Call

class CharacterRepository(
    private val apiService: CharacterApiService // constructor Injection
) {

    fun getCharacters(page: Int): Call<CharacterResponse> {
        return apiService.getCharacters(page)
    }

    fun searchCharacters(
        name: String,
        page: Int
    ): Call<CharacterResponse> {
        return apiService.searchCharacters(name, page)
    }
}
