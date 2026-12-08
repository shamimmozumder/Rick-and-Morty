
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.CharacterDetailsScreenDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sslwireless.rickandmorty.data.local.entity.CharacterEntity
import com.sslwireless.rickandmorty.presentation.components.CharacterImage
import com.sslwireless.rickandmorty.presentation.viewmodel.FavoriteViewModel
import org.koin.androidx.compose.koinViewModel

@Destination<RootGraph>
@Composable
fun FavoritesDestination(
    navigator: DestinationsNavigator
) {
    val viewModel: FavoriteViewModel = koinViewModel()
    val favorites by viewModel.favorites.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "My Favorites",
            style = MaterialTheme.typography.headlineMedium
        )

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No favorite characters yet!")
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                items(
                    items = favorites,
                    key = { it.id }
                ) { character ->
                    FavoriteCharacterCard(
                        character = character,
                        onDetailsClick = {
                            navigator.navigate(
                                CharacterDetailsScreenDestination(
                                    characterId = character.id
                                )
                            )
                        },
                        onRemoveClick = {
                            viewModel.removeFavorite(character)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoriteCharacterCard(
    character: CharacterEntity,
    onDetailsClick: () -> Unit,
    onRemoveClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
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

            Button(
                onClick = onDetailsClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Details")
            }

            OutlinedButton(
                onClick = onRemoveClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Remove from Favorites")
            }
        }
    }
}
