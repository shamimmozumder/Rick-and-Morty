
package com.sslwireless.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sslwireless.rickandmorty.data.remote.CharacterResponse
import com.sslwireless.rickandmorty.data.remote.RetrofitInstance
import com.sslwireless.rickandmorty.data.repository.CharacterRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : ComponentActivity() {

    private val characterText = mutableStateOf("Loading characters...")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = CharacterRepository(RetrofitInstance.api)

        repository.getCharacters(page = 1)
            .enqueue(object : Callback<CharacterResponse> {

                override fun onResponse(
                    call: Call<CharacterResponse>,
                    response: Response<CharacterResponse>
                ) {
                    if (response.isSuccessful) {
                        val firstCharacter =
                            response.body()?.results?.firstOrNull()

                        characterText.value = firstCharacter?.let {
                            "Name: ${it.name}\nStatus: ${it.status}\nSpecies: ${it.species}"
                        } ?: "No characters found"
                    } else {
                        characterText.value = "API Error: ${response.code()}"
                    }
                }

                override fun onFailure(
                    call: Call<CharacterResponse>,
                    t: Throwable
                ) {
                    characterText.value =
                        "Network Error: ${t.localizedMessage ?: "Unknown error"}"
                }
            })

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CharacterTestScreen(characterText.value)
                }
            }
        }
    }
}

@Composable
fun CharacterTestScreen(characterInfo: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Rick and Morty API Test",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = characterInfo,
            modifier = Modifier.padding(top = 20.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
