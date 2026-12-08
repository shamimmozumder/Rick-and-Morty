
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.ramcosta.composedestinations.generated.destinations.CharacterDetailsScreenDestination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sslwireless.rickandmorty.presentation.viewmodel.CharacterViewModel
import org.koin.androidx.compose.koinViewModel

@Destination<RootGraph>(start = true)
@Composable
fun MainScreenDestination(
    navigator: DestinationsNavigator
) {
    var selectedTab by remember {
        mutableStateOf("CHARACTERS")
    }

    val characterViewModel: CharacterViewModel = koinViewModel()

    Scaffold(
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = selectedTab == "CHARACTERS",
                    onClick = { selectedTab = "CHARACTERS" },
                    icon = { Text("C") },
                    label = { Text("Characters") }
                )

                NavigationBarItem(
                    selected = selectedTab == "FAVORITES",
                    onClick = { selectedTab = "FAVORITES" },
                    icon = { Text("F") },
                    label = { Text("Favorites") }
                )

                NavigationBarItem(
                    selected = selectedTab == "SETTINGS",
                    onClick = { selectedTab = "SETTINGS" },
                    icon = { Text("S") },
                    label = { Text("Settings") }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {

                "CHARACTERS" -> {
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

                "FAVORITES" -> {
                    FavoritesDestination(
                        navigator = navigator
                    )
                }

                "SETTINGS" -> {
                    SettingsDestination()
                }
            }
        }
    }
}
