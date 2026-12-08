
package com.sslwireless.rickandmorty.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.sslwireless.rickandmorty.data.remote.CharacterApiService
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import retrofit2.HttpException

class CharacterPagingSource(
    private val apiService: CharacterApiService,
    private val searchQuery: String? = null,
    private val statusFilter: String? = null
) : PagingSource<Int, CharacterDto>() {

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, CharacterDto> {

        val currentPage = params.key ?: 1

        return try {

            val response = if (searchQuery.isNullOrBlank()) {

                apiService.getCharacters(
                    page = currentPage,
                    status = statusFilter
                )

            } else {

                apiService.searchCharacters(
                    name = searchQuery,
                    page = currentPage,
                    status = statusFilter
                )
            }

            LoadResult.Page(
                data = response.results,
                prevKey = if (currentPage == 1) {
                    null
                } else {
                    currentPage - 1
                },
                nextKey = if (currentPage < response.info.pages) {
                    currentPage + 1
                } else {
                    null
                }
            )

        } catch (exception: HttpException) {

            // API returns 404 when no characters match.
            // Treat it as an empty result instead of an error.

            if (exception.code() == 404) {

                LoadResult.Page(
                    data = emptyList(),
                    prevKey = null,
                    nextKey = null
                )

            } else {

                LoadResult.Error(exception)
            }

        } catch (exception: Exception) {

            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, CharacterDto>
    ): Int? {

        return state.anchorPosition?.let { position ->

            state.closestPageToPosition(position)?.let { page ->

                page.prevKey?.plus(1)
                    ?: page.nextKey?.minus(1)
            }
        }
    }
}
