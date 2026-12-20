package com.example.simpletipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale

class SecondaryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bill = intent.getDoubleExtra("bill", 0.0)
        val tip = intent.getDoubleExtra("tip", 20.0)

        val tipAmount = bill * tip / 100
        val total = bill + tipAmount

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Tip Results",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(String.format(Locale.US, "Bill Amount: $%.2f", bill))

                    Text("Tip Percentage: $tip%")

                    Text(String.format(Locale.US, "Tip Amount: $%.2f", tipAmount))

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        String.format(Locale.US, "Total Bill: $%.2f", total),
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(onClick = { finish() }) {
                        Text("Back")
                    }
                }
            }
        }
    }
}