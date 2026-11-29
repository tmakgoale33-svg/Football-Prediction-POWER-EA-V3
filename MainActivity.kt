package com.powerfootball.app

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
import kotlin.random.Random

data class Match(val home: String, val away: String, val league: String, val homeOdds: Double, val drawOdds: Double, val awayOdds: Double)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PowerFootballApp() }
    }
}

@Composable
fun PowerFootballApp() {
    val matches = remember {
        listOf(
            Match("Manchester City", "Brighton", "Premier League • Demo fixture", 1.62, 4.10, 5.20),
            Match("Arsenal", "Aston Villa", "Premier League • Demo fixture", 1.78, 3.80, 4.60),
            Match("Real Madrid", "Sevilla", "La Liga • Demo fixture", 1.48, 4.50, 6.80),
            Match("Inter Milan", "Atalanta", "Serie A • Demo fixture", 2.05, 3.40, 3.45)
        )
    }
    var tab by remember { mutableStateOf("Scanner") }
    var bankroll by remember { mutableStateOf(100.0) }
    var stake by remember { mutableStateOf("5") }
    var history by remember { mutableStateOf(listOf<String>()) }
    var selected by remember { mutableStateOf(matches.first()) }
    MaterialTheme {
        Scaffold(topBar = { TopAppBar(title = { Text("⚽ Football Prediction POWER EA") }) }) { pad ->
            Column(Modifier.padding(pad).padding(16.dp)) {
                Text("V1 • BETWAY COMPANION", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Scanner", "Paper Bet", "History").forEach {
                        FilterChip(selected = tab == it, onClick = { tab = it }, label = { Text(it) })
                    }
                }
                Spacer(Modifier.height(12.dp))
                when (tab) {
                    "Scanner" -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        item {
                            Card { Column(Modifier.padding(12.dp)) {
                                Text("Match scanner", style = MaterialTheme.typography.titleLarge)
                                Text("Demo fixtures only. Connect a licensed live-data API for real fixtures and odds.")
                            } }
                        }
                        items(matches) { match ->
                            val signal = signalFor(match)
                            Card(onClick = { selected = match; tab = "Paper Bet" }) {
                                Column(Modifier.padding(14.dp)) {
                                    Text("${match.home}  vs  ${match.away}", style = MaterialTheme.typography.titleMedium)
                                    Text(match.league, style = MaterialTheme.typography.bodySmall)
                                    Spacer(Modifier.height(5.dp))
                                    Text("$signal signal • 1X2 model")
                                    Text("1: ${match.homeOdds}   X: ${match.drawOdds}   2: ${match.awayOdds}")
                                    Text("Goals: ${goalsTip(match)} | BTTS: ${if (match.homeOdds < 2.0 && match.awayOdds < 4.0) "Possible" else "Unclear"}")
                                    Text("Correct score lean: ${scoreTip(match)} | Corners: 8–11 (estimate)")
                                    Text("Tap to paper bet", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                        }
                    }
                    "Paper Bet" -> Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Paper betting simulator", style = MaterialTheme.typography.titleLarge)
                        Text("Virtual balance: R ${"%.2f".format(bankroll)}")
                        Text("Selected: ${selected.home} vs ${selected.away}")
                        Text("Suggested pick: ${if (selected.homeOdds <= selected.awayOdds) "Home win" else "Away win"}")
                        OutlinedTextField(value = stake, onValueChange = { stake = it }, label = { Text("Virtual stake (R)") })
                        Button(onClick = {
                            val amount = stake.toDoubleOrNull() ?: 0.0
                            if (amount > 0 && amount <= bankroll) {
                                bankroll -= amount
                                history = listOf("Placed R ${"%.2f".format(amount)} paper stake on ${selected.home} vs ${selected.away} (pending)") + history
                            }
                        }) { Text("Place paper bet") }
                        Text("Paper bets do not place real wagers and do not guarantee returns.")
                    }
                    else -> Column {
                        Text("Prediction / paper-bet history", style = MaterialTheme.typography.titleLarge)
                        Text("Virtual balance: R ${"%.2f".format(bankroll)}")
                        if (history.isEmpty()) Text("No paper bets yet.")
                        history.forEach { Text("• $it") }
                        TextButton(onClick = { history = emptyList() }) { Text("Clear history") }
                    }
                }
            }
        }
    }
}

fun signalFor(m: Match): String {
    val best = minOf(m.homeOdds, m.drawOdds, m.awayOdds)
    return when {
        best <= 1.65 -> "Strong"
        best <= 2.10 -> "Medium"
        else -> "Wait"
    }
}
fun goalsTip(m: Match): String = if (m.homeOdds < 1.75) "Over 1.5 lean" else "Wait / Under-over unclear"
fun scoreTip(m: Match): String = if (m.homeOdds < 1.7) "2-0 / 2-1" else "1-1 / 1-2"
