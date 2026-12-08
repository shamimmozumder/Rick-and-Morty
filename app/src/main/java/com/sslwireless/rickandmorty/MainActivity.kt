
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
import androidx.lifecycle.ViewModelProvider
import com.sslwireless.rickandmorty.data.preferences.PreferencesManager
import com.sslwireless.rickandmorty.presentation.viewmodel.SettingsViewModel
import com.sslwireless.rickandmorty.presentation.viewmodel.SettingsViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferencesManager = PreferencesManager(applicationContext)

        val factory = SettingsViewModelFactory(preferencesManager)

        val viewModel = ViewModelProvider(
            this,
            factory
        )[SettingsViewModel::class.java]

        setContent {
            val theme by viewModel.theme.collectAsState()
            val viewType by viewModel.viewType.collectAsState()

            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SettingsTestScreen(
                        theme = theme,
                        viewType = viewType,
                        onThemeChange = viewModel::updateTheme,
                        onViewTypeChange = viewModel::updateViewType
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
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Selected Theme: $theme",
            modifier = Modifier.padding(top = 24.dp)
        )

        Button(
            onClick = { onThemeChange("LIGHT") }
        ) {
            Text("Light Theme")
        }

        Button(
            onClick = { onThemeChange("DARK") }
        ) {
            Text("Dark Theme")
        }

        Button(
            onClick = { onThemeChange("SYSTEM") }
        ) {
            Text("System Default")
        }

        Text(
            text = "Selected View: $viewType",
            modifier = Modifier.padding(top = 24.dp)
        )

        Button(
            onClick = { onViewTypeChange("LIST") }
        ) {
            Text("List View")
        }

        Button(
            onClick = { onViewTypeChange("GRID") }
        ) {
            Text("Grid View")
        }
    }
}
