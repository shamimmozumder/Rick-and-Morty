
package com.sslwireless.rickandmorty.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class CharacterViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val currentSearchQuery = searchQuery.asStateFlow()

    private val statusFilter = MutableStateFlow<String?>(null)

    val currentStatusFilter = statusFilter.asStateFlow()

    val characters = combine(
        searchQuery.debounce(400),
        statusFilter
    ) { query, status ->

        query.trim() to status

    }.distinctUntilChanged()

        .flatMapLatest { (query, status) ->

            characterRepository.getCharactersPaging(
                searchQuery = query.takeIf { it.isNotBlank() },
                statusFilter = status
            )
        }

        .cachedIn(viewModelScope)

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun updateStatusFilter(status: String?) {
        statusFilter.value = status
    }
}
