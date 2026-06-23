package com.example.a211805_yasminhanani_drnazatul_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.a211805_yasminhanani_drnazatul_lab3.ui.theme.Lab3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            var darkMode by remember { mutableStateOf(true) }

            Lab3Theme(darkTheme = darkMode) {

                Surface(modifier = Modifier.fillMaxSize()) {

                    HydrationApp(
                        darkMode = darkMode,
                        onToggleDark = { darkMode = it }
                    )
                }
            }
        }
    }
}

/* ---------- DATA ---------- */
data class WeekDay(val day: String, val intake: Int)

/* ---------- BADGE ---------- */
fun getBadge(total: Int): String {
    return when {
        total >= 2000 -> "💎 Hydration King"
        total >= 1500 -> "🔥 Doing Great"
        total >= 1000 -> "👍 On Track"
        else -> "🥤 Start Hydrating"
    }
}

/* ---------- UI ---------- */
@Composable
fun HydrationApp(
    darkMode: Boolean,
    onToggleDark: (Boolean) -> Unit
) {

    var input by remember { mutableStateOf("") }
    var total by remember { mutableStateOf(900) }
    val goal = 2000

    val weekly = listOf(
        WeekDay("Mon", 1800),
        WeekDay("Tue", 1500),
        WeekDay("Wed", 2100),
        WeekDay("Thu", 1700),
        WeekDay("Fri", 1900),
        WeekDay("Sat", 1200),
        WeekDay("Sun", 900)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F2027))
            .padding(16.dp)
    ) {

        Text("StayHydrate 💧", color = Color.White)

        Spacer(Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Dark Mode", color = Color.White)

            Switch(
                checked = darkMode,
                onCheckedChange = onToggleDark
            )
        }

        Spacer(Modifier.height(16.dp))

        /* PROGRESS */
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E3C3A)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {

                Text("Today's Progress", color = Color.White)

                Spacer(Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { total.toFloat() / goal.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape),
                    color = Color(0xFF4CAF50)
                )

                Spacer(Modifier.height(10.dp))

                Text("$total ml / $goal ml", color = Color.LightGray)
            }
        }

        Spacer(Modifier.height(16.dp))

        /* INPUT */
        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Add water (ml)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(10.dp))

                Button(
                    onClick = {
                        val v = input.toIntOrNull() ?: 0
                        if (v > 0) {
                            total += v
                            input = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Drink 💧")
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        /* BADGE */
        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Badge")
                Text(getBadge(total), color = Color(0xFF2E7D32))
            }
        }

        Spacer(Modifier.height(16.dp))

        Text("Weekly Overview", color = Color.White)

        Spacer(Modifier.height(10.dp))

        WeeklyChart(weekly)
    }
}

/* ---------- CHART ---------- */
@Composable
fun WeeklyChart(data: List<WeekDay>) {

    val max = data.maxOf { it.intake }.toFloat()

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        data.forEach {

            val height = (120f * (it.intake.toFloat() / max)).dp

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Box(
                    modifier = Modifier
                        .height(height)
                        .width(18.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFF4CAF50))
                )

                Spacer(Modifier.height(6.dp))

                Text(it.day, color = Color.White)
            }
        }
    }
}