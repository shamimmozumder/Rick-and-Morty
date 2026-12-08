
package com.sslwireless.rickandmorty.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CharacterApiService {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("status") status: String? = null
    ): CharacterResponse

    @GET("character")
    suspend fun searchCharacters(
        @Query("name") name: String,
        @Query("page") page: Int,
        @Query("status") status: String? = null
    ): CharacterResponse

    @GET("character/{id}")
    suspend fun getCharacterDetails(
        @Path("id") characterId: Int
    ): CharacterDto
}
