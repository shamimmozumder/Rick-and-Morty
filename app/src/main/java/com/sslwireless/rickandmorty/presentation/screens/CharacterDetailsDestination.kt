package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph

@Destination<RootGraph>
@Composable
fun CharacterDetailsScreen(
    characterId: Int
) {
    Text(text = "Character ID: $characterId")
}