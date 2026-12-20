package com.example.simpletipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class HelpActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier.fillMaxSize().padding(32.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Help")

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "The Tip Calculator helps users calculate " +
                                "their tip and total bill amount."
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "Enter your bill amount and tip percentage, " +
                                "then select Calculate Tip."
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "Preferences allow you to save your default " +
                                "tip percentage for future calculations."
                    )
                }
            }
        }
    }
}