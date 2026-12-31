package com.secretai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SecretAIApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecretAIApp() {
    var mode by remember { mutableStateOf("Online") }
    var prompt by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Starter app — AI connection belum dipasang.") }
    val messages = remember { mutableStateListOf("Secret AI sedia. Pilih Online atau Local.") }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Secret AI") })
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Hybrid AI • Gemini + Gemma", style = MaterialTheme.typography.titleMedium)
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    listOf("Online", "Local").forEachIndexed { index, option ->
                        SegmentedButton(
                            selected = mode == option,
                            onClick = { mode = option },
                            shape = SegmentedButtonDefaults.itemShape(index, 2)
                        ) { Text(option) }
                    }
                }
                Text("Mod: $mode")
                Text(status, style = MaterialTheme.typography.bodySmall)
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(messages) { message ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text(message, modifier = Modifier.padding(12.dp))
                        }
                    }
                }
                OutlinedTextField(
                    value = prompt,
                    onValueChange = { prompt = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Tulis mesej") },
                    minLines = 2
                )
                Button(
                    onClick = {
                        if (prompt.isNotBlank()) {
                            messages.add("Kamu: $prompt")
                            messages.add("Secret AI: Sambungan $mode belum dikonfigurasi.")
                            prompt = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Hantar") }
            }
        }
    }
}
