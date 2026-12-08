
package com.sslwireless.rickandmorty.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.sslwireless.rickandmorty.data.paging.CharacterPagingSource
import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.data.remote.CharacterResponse
import kotlinx.coroutines.flow.Flow

class CharacterRepository(
    private val apiService: CharacterApiService
) {

    suspend fun getCharacters(page: Int): CharacterResponse =
        apiService.getCharacters(page)

    suspend fun searchCharacters(
        name: String,
        page: Int
    ): CharacterResponse =
        apiService.searchCharacters(name, page)

    suspend fun getCharacterDetails(
        characterId: Int
    ): CharacterDto =
        apiService.getCharacterDetails(characterId)

    fun getCharactersPaging(
        searchQuery: String? = null,
        statusFilter: String? = null
    ): Flow<PagingData<CharacterDto>> {

        return Pager(
            config = PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                CharacterPagingSource(
                    apiService = apiService,
                    searchQuery = searchQuery,
                    statusFilter = statusFilter
                )
            }
        ).flow
    }
}
