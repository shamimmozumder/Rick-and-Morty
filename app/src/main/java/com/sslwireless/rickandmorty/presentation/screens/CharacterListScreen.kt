
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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

@Composable
fun CharacterListScreen(
    viewModel: CharacterViewModel,
    onCharacterClick: (CharacterDto) -> Unit,
    onFavoritesClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val characters = viewModel.characters.collectAsLazyPagingItems()
    val searchQuery by viewModel.currentSearchQuery.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Rick and Morty Characters",
            style = MaterialTheme.typography.headlineSmall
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

        // Favorites navigation button
        Button(
            onClick = onFavoritesClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("My Favorites")
        }

        // Settings navigation button
        OutlinedButton(
            onClick = onSettingsClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Settings")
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

            // Initial loading error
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

            // Character list
            else -> {

                if (characters.itemCount == 0) {
                    Text(
                        text = "No characters found.",
                        modifier = Modifier.padding(16.dp)
                    )
                } else {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(
                            count = characters.itemCount
                        ) { index ->

                            val character = characters[index]

                            if (character != null) {

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            onCharacterClick(character)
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
                        }

                        // Next page loading
                        if (characters.loadState.append is LoadState.Loading) {
                            item {
                                CircularProgressIndicator(
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }

                        // Next page error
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
