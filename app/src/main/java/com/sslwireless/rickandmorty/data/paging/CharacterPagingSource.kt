
package com.sslwireless.rickandmorty.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.remote.CharacterDto

class CharacterPagingSource(
    private val apiService: CharacterApiService,
    private val searchQuery: String? = null
) : PagingSource<Int, CharacterDto>() {

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, CharacterDto> {

        return try {
            val currentPage = params.key ?: 1

            val response = if (searchQuery.isNullOrBlank()) {
                apiService.getCharacters(currentPage)
            } else {
                apiService.searchCharacters(
                    name = searchQuery,
                    page = currentPage
                )
            }

            LoadResult.Page(
                data = response.results,
                prevKey = if (currentPage == 1) null
                else currentPage - 1,

                nextKey = if (currentPage < response.info.pages) {
                    currentPage + 1
                } else {
                    null
                }
            )

        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, CharacterDto>
    ): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.let { page ->
                page.prevKey?.plus(1) ?: page.nextKey?.minus(1)
            }
        }
    }
}
