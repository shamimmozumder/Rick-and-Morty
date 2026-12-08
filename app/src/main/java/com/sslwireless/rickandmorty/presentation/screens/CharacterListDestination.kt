
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.FavoritesDestinationDestination
import com.ramcosta.composedestinations.generated.destinations.SettingsDestinationDestination
import com.ramcosta.composedestinations.generated.destinations.CharacterDetailsScreenDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sslwireless.rickandmorty.presentation.viewmodel.CharacterViewModel
import org.koin.androidx.compose.koinViewModel

@Destination<RootGraph>(start = true)
@Composable
fun CharacterListDestination(
    navigator: DestinationsNavigator
) {

    val characterViewModel: CharacterViewModel = koinViewModel()

    CharacterListScreen(
        viewModel = characterViewModel,

        // Open character details
        onCharacterClick = { character ->
            navigator.navigate(
                CharacterDetailsScreenDestination(
                    characterId = character.id
                )
            )
        },

        // Open favorites screen
        onFavoritesClick = {
            navigator.navigate(
                FavoritesDestinationDestination
            )
        },

        // Open settings screen
        onSettingsClick = {
            navigator.navigate(
                SettingsDestinationDestination
            )
        }
    )
}
