
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.presentation.components.CharacterImage
import com.sslwireless.rickandmorty.presentation.viewmodel.CharacterViewModel
import com.sslwireless.rickandmorty.presentation.viewmodel.SettingsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun CharacterListScreen(
    viewModel: CharacterViewModel,
    onCharacterClick: (CharacterDto) -> Unit
) {

    val characters = viewModel.characters.collectAsLazyPagingItems()

    val searchQuery by viewModel.currentSearchQuery.collectAsState()

    val statusFilter by viewModel.currentStatusFilter.collectAsState()

    val settingsViewModel: SettingsViewModel = koinViewModel()

    val viewType by settingsViewModel.viewType.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {

        Text(
            text = "Rick and Morty Characters",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = {
                viewModel.updateSearchQuery(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            label = {
                Text("Search characters")
            },
            singleLine = true
        )

        // Character status filters

        Text(
            text = "Filter by Status",
            style = MaterialTheme.typography.titleSmall
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            FilterChip(
                selected = statusFilter == null,
                onClick = {
                    viewModel.updateStatusFilter(null)
                },
                label = {
                    Text("All")
                }
            )

            FilterChip(
                selected = statusFilter == "Alive",
                onClick = {
                    viewModel.updateStatusFilter("Alive")
                },
                label = {
                    Text("Alive")
                }
            )

            FilterChip(
                selected = statusFilter == "Dead",
                onClick = {
                    viewModel.updateStatusFilter("Dead")
                },
                label = {
                    Text("Dead")
                }
            )

            FilterChip(
                selected = statusFilter == "Unknown",
                onClick = {
                    viewModel.updateStatusFilter("Unknown")
                },
                label = {
                    Text("Unknown")
                }
            )
        }

        when {

            // Initial loading

            characters.loadState.refresh is LoadState.Loading -> {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()
                    Text("Loading characters...")
                }
            }

            // Initial error

            characters.loadState.refresh is LoadState.Error -> {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text("Failed to load characters")

                    Button(
                        onClick = {
                            characters.retry()
                        }
                    ) {
                        Text("Retry")
                    }
                }
            }

            // Empty result

            characters.itemCount == 0 -> {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "No characters found.",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Try another name or status filter."
                    )
                }
            }

            // Character list or grid

            else -> {

                if (viewType == "GRID") {

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(characters.itemCount) { index ->

                            val character = characters[index]

                            if (character != null) {

                                CharacterCard(
                                    character = character,
                                    onClick = {
                                        onCharacterClick(character)
                                    }
                                )
                            }
                        }

                        if (characters.loadState.append is LoadState.Loading) {
                            item {
                                CircularProgressIndicator(
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }

                        if (characters.loadState.append is LoadState.Error) {
                            item {
                                Button(
                                    onClick = {
                                        characters.retry()
                                    }
                                ) {
                                    Text("Retry")
                                }
                            }
                        }
                    }

                } else {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(characters.itemCount) { index ->

                            val character = characters[index]

                            if (character != null) {

                                CharacterCard(
                                    character = character,
                                    onClick = {
                                        onCharacterClick(character)
                                    }
                                )
                            }
                        }

                        if (characters.loadState.append is LoadState.Loading) {
                            item {
                                CircularProgressIndicator(
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }

                        if (characters.loadState.append is LoadState.Error) {
                            item {
                                Button(
                                    onClick = {
                                        characters.retry()
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Load more - Retry")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterCard(
    character: CharacterDto,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {

        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            CharacterImage(
                imageUrl = character.image,
                characterName = character.name
            )

            Text(
                text = character.name,
                style = MaterialTheme.typography.titleMedium
            )

            Text("Status: ${character.status}")

            Text("Species: ${character.species}")
        }
    }
}
