package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.ramcosta.composedestinations.generated.destinations.CharacterDetailsScreenDestination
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
        onCharacterClick = { character ->
            navigator.navigate(
                CharacterDetailsScreenDestination(
                    characterId = character.id
                )
            )
        }
    )
}