
package com.sslwireless.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.sslwireless.rickandmorty.data.remote.CharacterDto
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import com.sslwireless.rickandmorty.presentation.components.CharacterImage
import com.sslwireless.rickandmorty.presentation.viewmodel.FavoriteViewModel
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val characterRepository: CharacterRepository by inject()
    private val favoriteViewModel: FavoriteViewModel by viewModel()

    private var character by mutableStateOf<CharacterDto?>(null)
    private var isLoading by mutableStateOf(true)
    private var errorMessage by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        loadCharacter()

        setContent {
            val favorites by favoriteViewModel.favorites.collectAsState()

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        when {
                            isLoading -> {
                                CircularProgressIndicator()
                                Text("Loading character...")
                            }

                            errorMessage != null -> {
                                Text(errorMessage ?: "Something went wrong")
                            }

                            character != null -> {
                                val currentCharacter = character!!

                                val isFavorite by favoriteViewModel
                                    .isFavorite(currentCharacter.id)
                                    .collectAsState(initial = false)

                                CharacterImage(
                                    imageUrl = currentCharacter.image,
                                    characterName = currentCharacter.name
                                )

                                Text(
                                    text = currentCharacter.name,
                                    style = MaterialTheme.typography.headlineSmall
                                )

                                Text("Status: ${currentCharacter.status}")
                                Text("Species: ${currentCharacter.species}")

                                Button(
                                    onClick = {
                                        favoriteViewModel.toggleFavorite(
                                            currentCharacter
                                        )
                                    }
                                ) {
                                    Text(
                                        if (isFavorite) {
                                            "Remove from Favorites"
                                        } else {
                                            "Add to Favorites"
                                        }
                                    )
                                }

                                Text("Saved Favorites: ${favorites.size}")

                                Text(
                                    text = "Favorite Characters",
                                    style = MaterialTheme.typography.titleMedium
                                )

                                favorites.forEach { favorite ->
                                    Text(favorite.name)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun loadCharacter() {
        lifecycleScope.launch {
            try {
                isLoading = true
                errorMessage = null

                val response = characterRepository.getCharacters(page = 1)

                character = response.results.firstOrNull()

                if (character == null) {
                    errorMessage = "No character found"
                }

            } catch (e: Exception) {
                errorMessage = "Failed to load character: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
}
