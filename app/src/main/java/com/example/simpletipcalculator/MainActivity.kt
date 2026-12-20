package com.example.simpletipcalculator

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.LifecycleEventObserver

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                var bill by remember { mutableStateOf("") }
                val prefs = getSharedPreferences("settings", MODE_PRIVATE)

                var tip by remember {
                    mutableStateOf(
                        prefs.getString("defaultTip", "20") ?: "20"
                    )
                }

                val lifecycleOwner = LocalLifecycleOwner.current

                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                            tip = prefs.getString("defaultTip", "20") ?: "20"
                        }
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)

                    onDispose {
                        lifecycleOwner.lifecycle.removeObserver(observer)
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Tip Calculator",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                        value = bill,
                        onValueChange = { bill = it },
                        label = { Text("Bill Amount ($)") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = tip,
                        onValueChange = { tip = it },
                        label = { Text("Tip Percentage (%)") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        enabled = bill.toDoubleOrNull()?.let { it.isFinite() && it >= 0 } == true &&
                                tip.toDoubleOrNull()?.let { it.isFinite() && it >= 0 } == true,
                        onClick = {
                            val intent = Intent(
                                this@MainActivity,
                                SecondaryActivity::class.java
                            )

                            intent.putExtra("bill", bill.toDouble())
                            intent.putExtra("tip", tip.toDouble())

                            startActivity(intent)
                        }
                    ) {
                        Text("Calculate Tip")
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = {
                        startActivity(
                            Intent(this@MainActivity, PreferencesActivity::class.java)
                        )
                    }) {
                        Text("Preferences")
                    }

                    Button(onClick = {
                        startActivity(
                            Intent(this@MainActivity, HelpActivity::class.java)
                        )
                    }) {
                        Text("Help")
                    }
                }
            }
        }
    }
}