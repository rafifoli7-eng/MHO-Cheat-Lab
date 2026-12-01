package com.cart3r.mholab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MhoLabTheme {
                MhoLabApp()
            }
        }
    }
}

@Composable
fun MhoLabApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "MHO CHEAT LAB",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    "OFFLINE COMPANION TOOL",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        },
        bottomBar = {
            NavigationBar {
                listOf("Home", "Damage", "Stamina").forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {},
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            when (selectedTab) {
                0 -> DashboardScreen()
                1 -> DamageScreen()
                2 -> StaminaScreen()
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("COMMAND CENTER", style = MaterialTheme.typography.titleLarge)
        InfoCard("SYSTEM STATUS", "All local simulators operational")
        InfoCard("DAMAGE ENGINE", "Ready for calculations")
        InfoCard("STAMINA ENGINE", "Ready for simulation")
        InfoCard("BUILD VERSION", "MHO Lab v1.0.0")
        Text(
            "This app is an offline companion simulator. It does not modify or connect to the game.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun InfoCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(
                title,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun DamageScreen() {
    var base by remember { mutableStateOf("100") }
    var multiplier by remember { mutableStateOf("1.5") }

    val result = runCatching {
        CombatEngine.calculate(
            base.toDouble(),
            multiplier.toDouble()
        )
    }.getOrNull()

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("DAMAGE CALCULATOR", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = base,
            onValueChange = { base = it },
            label = { Text("Base Damage") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = multiplier,
            onValueChange = { multiplier = it },
            label = { Text("Multiplier") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        InfoCard(
            "SIMULATED RESULT",
            result?.let { "%.2f".format(it.finalDamage) }
                ?: "Enter valid non-negative numbers"
        )
    }
}

@Composable
fun StaminaScreen() {
    var current by remember { mutableDoubleStateOf(50.0) }
    val maximum = 100.0

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("STAMINA SIMULATOR", style = MaterialTheme.typography.titleLarge)

        Text(
            "${current.toInt()} / ${maximum.toInt()}",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        LinearProgressIndicator(
            progress = { (current / maximum).toFloat() },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = {
                    current = StaminaSimulator.consume(current, 10.0)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("-10")
            }

            Button(
                onClick = {
                    current = StaminaSimulator.regenerate(current, maximum, 10.0)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("+10")
            }
        }

        OutlinedButton(
            onClick = { current = maximum },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("RESET")
        }

        Text(
            "Local stamina simulation only. No game data is changed.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}
