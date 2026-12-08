
package com.sslwireless.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {

    private val characterRepository: CharacterRepository by inject()

    private var character by mutableStateOf<CharacterDto?>(null)
    private var isLoading by mutableStateOf(true)
    private var errorMessage by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        loadCharacter()

        setContent {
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
                                CharacterImage(
                                    imageUrl = character!!.image,
                                    characterName = character!!.name
                                )

                                Text(
                                    text = character!!.name,
                                    style = MaterialTheme.typography.headlineSmall
                                )

                                Text("Status: ${character!!.status}")
                                Text("Species: ${character!!.species}")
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
