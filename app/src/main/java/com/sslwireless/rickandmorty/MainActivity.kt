
package com.sslwireless.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sslwireless.rickandmorty.presentation.viewmodel.SettingsViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val settingsViewModel: SettingsViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val theme by settingsViewModel.theme.collectAsState()
            val viewType by settingsViewModel.viewType.collectAsState()

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SettingsTestScreen(
                        theme = theme,
                        viewType = viewType,
                        onThemeChange = settingsViewModel::updateTheme,
                        onViewTypeChange = settingsViewModel::updateViewType
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsTestScreen(
    theme: String,
    viewType: String,
    onThemeChange: (String) -> Unit,
    onViewTypeChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Koin + DataStore Test",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Selected Theme: $theme",
            modifier = Modifier.padding(top = 24.dp)
        )

        Button(onClick = { onThemeChange("LIGHT") }) {
            Text("Light Theme")
        }

        Button(onClick = { onThemeChange("DARK") }) {
            Text("Dark Theme")
        }

        Button(onClick = { onThemeChange("SYSTEM") }) {
            Text("System Default")
        }

        Text(
            text = "Selected View: $viewType",
            modifier = Modifier.padding(top = 24.dp)
        )

        Button(onClick = { onViewTypeChange("LIST") }) {
            Text("List View")
        }

        Button(onClick = { onViewTypeChange("GRID") }) {
            Text("Grid View")
        }
    }
}
