
package com.sslwireless.rickandmorty.data.remote

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApiService {

    @GET("character")
    fun getCharacters(
        @Query("page") page: Int
    ): Call<CharacterResponse>

    @GET("character")
    fun searchCharacters(
        @Query("name") name: String,
        @Query("page") page: Int
    ): Call<CharacterResponse>
}
