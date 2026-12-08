
package com.sslwireless.rickandmorty.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalCoroutinesApi::class)
class CharacterViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    // Stores the current search text
    private val searchQuery = MutableStateFlow("")

    // Exposes the current search text to UI
    val currentSearchQuery = searchQuery

    // Loads characters according to the search query
    val characters: Flow<PagingData<CharacterDto>> =
        searchQuery
            .flatMapLatest { query ->

                characterRepository.getCharactersPaging(
                    searchQuery = query.takeIf {
                        it.isNotBlank()
                    }
                )
            }
            .cachedIn(viewModelScope)

    // Updates search text
    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }
}
