
package com.sslwireless.rickandmorty.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootGraph
import com.sslwireless.rickandmorty.presentation.viewmodel.SettingsViewModel
import org.koin.androidx.compose.koinViewModel

@Destination<RootGraph>
@Composable
fun SettingsDestination() {
    val viewModel: SettingsViewModel = koinViewModel()

    val theme by viewModel.theme.collectAsState()
    val viewType by viewModel.viewType.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "App Theme",
            style = MaterialTheme.typography.titleMedium
        )

        listOf("SYSTEM", "LIGHT", "DARK").forEach { option ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(option)

                RadioButton(
                    selected = theme == option,
                    onClick = {
                        viewModel.updateTheme(option)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Character View",
            style = MaterialTheme.typography.titleMedium
        )

        listOf("LIST", "GRID").forEach { option ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(option)

                RadioButton(
                    selected = viewType == option,
                    onClick = {
                        viewModel.updateViewType(option)
                    }
                )
            }
        }
    }
}
