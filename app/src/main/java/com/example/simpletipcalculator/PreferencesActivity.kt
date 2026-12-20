package com.example.simpletipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class PreferencesActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("settings", MODE_PRIVATE)

        setContent {
            MaterialTheme {
                var tip by remember {
                    mutableStateOf(
                        prefs.getString("defaultTip", "15") ?: "15"
                    )
                }

                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Preferences")

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = tip,
                        onValueChange = { tip = it },
                        label = { Text("Default Tip Percentage") }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        enabled = tip.toDoubleOrNull()?.let {
                            it.isFinite() && it >= 0
                        } == true,
                        onClick = {
                            prefs.edit()
                                .putString("defaultTip", tip)
                                .apply()
                            finish()
                        }
                    ) {
                        Text("Save Preferences")
                    }
                }
            }
        }
    }
}