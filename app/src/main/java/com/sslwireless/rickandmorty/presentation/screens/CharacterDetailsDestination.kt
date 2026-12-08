
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.sslwireless.rickandmorty.presentation.components.CharacterImage
import com.sslwireless.rickandmorty.presentation.viewmodel.CharacterDetailsViewModel
import com.sslwireless.rickandmorty.presentation.viewmodel.FavoriteViewModel
import org.koin.androidx.compose.koinViewModel

@Destination<RootGraph>
@Composable
fun CharacterDetailsScreen(
    characterId: Int
) {
    val viewModel: CharacterDetailsViewModel = koinViewModel()
    val favoriteViewModel: FavoriteViewModel = koinViewModel()

    val character by viewModel.character.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val isFavorite by favoriteViewModel
        .isFavorite(characterId)
        .collectAsState(initial = false)

    LaunchedEffect(characterId) {
        viewModel.loadCharacterDetails(characterId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Character Details",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        when {
            isLoading -> {
                CircularProgressIndicator()
                Text("Loading character details...")
            }

            error != null -> {
                Text(
                    text = error ?: "Something went wrong",
                    color = MaterialTheme.colorScheme.error
                )

                Button(
                    onClick = {
                        viewModel.loadCharacterDetails(characterId)
                    }
                ) {
                    Text("Retry")
                }
            }

            character != null -> {
                val currentCharacter = character!!

                CharacterImage(
                    imageUrl = currentCharacter.image,
                    characterName = currentCharacter.name
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = currentCharacter.name,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                DetailItem("Status", currentCharacter.status)
                DetailItem("Species", currentCharacter.species)
                DetailItem("Gender", currentCharacter.gender)
                DetailItem("Origin", currentCharacter.origin.name)
                DetailItem("Location", currentCharacter.location.name)

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        favoriteViewModel.toggleFavorite(currentCharacter)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isFavorite) {
                            "♥ Remove from Favorites"
                        } else {
                            "♡ Add to Favorites"
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailItem(
    title: String,
    value: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
