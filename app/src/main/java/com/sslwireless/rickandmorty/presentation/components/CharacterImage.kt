
package com.sslwireless.rickandmorty.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun CharacterImage(
    imageUrl: String,
    characterName: String
) {
    AsyncImage(
        model = imageUrl,
        contentDescription = characterName,
        modifier = Modifier
            .size(160.dp)
            .clip(RoundedCornerShape(12.dp))
    )
}
