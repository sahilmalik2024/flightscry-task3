package com.example.flightscry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Scaffold

// Backpack Compose imports
import net.skyscanner.backpack.compose.theme.BpkTheme
import net.skyscanner.backpack.compose.text.BpkText
import net.skyscanner.backpack.compose.card.BpkCard

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FlightscryUI()
        }
    }
}

@Composable
fun FlightscryUI() {
    BpkTheme {   // Applies Skyscanner Backpack Design
        Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(20.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                FlightCard(
                    title = "Flight SKY-423"
                )

                FlightCard(
                    title = "Departure",
                    code = "LHR",     // sample airport code
                    time = "08:45"
                )

                FlightCard(
                    title = "Arrival",
                    code = "DXB",     // sample airport code
                    time = "11:15"
                )
            }
        }
    }
}

@Composable
fun FlightCard(title: String, code: String? = null, time: String? = null) {
    BpkCard {
        Column(modifier = Modifier.padding(20.dp)) {
            BpkText(text = title, style = BpkTheme.typography.heading3)

            code?.let {
                Spacer(Modifier.height(6.dp))
                BpkText(text = it, style = BpkTheme.typography.heading1)
            }

            time?.let {
                Spacer(Modifier.height(6.dp))
                BpkText(text = it, style = BpkTheme.typography.heading2)
            }
        }
    }
}
