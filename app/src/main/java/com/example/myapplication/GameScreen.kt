package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {
    val players by viewModel.players.collectAsState()
    val currentPlayerIndex by viewModel.currentPlayerIndex.collectAsState()
    val board by viewModel.currentBoard.collectAsState()
    val lastDiceRoll by viewModel.lastDiceRoll.collectAsState()
    val isGameStarted by viewModel.isGameStarted.collectAsState()

    // Track winner locally to pause screen
    var winner by remember { mutableStateOf<Player?>(null) }

    // Show dialog once a player wins
    LaunchedEffect(players) {
        if (winner == null) {
            val winPlayer = players.find { it.position == 100 }
            if (winPlayer != null) {
                winner = winPlayer
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (board != null && isGameStarted) {
            GameBoard(
                board = board!!,
                players = players,
                currentPlayerIndex = currentPlayerIndex,
                onPlayerClick = {},
                onRollDice = {
                    if (winner == null) {
                        viewModel.rollDiceAndMove()
                    }
                }
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Player ${players[currentPlayerIndex].name}'s Turn (Rolled: $lastDiceRoll)",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        if (winner == null) {
                            viewModel.rollDiceAndMove()
                        }
                    }
                ) {
                    Text("Roll Dice")
                }
            }
        }

        // Win dialog
        if (winner != null) {
            AlertDialog(
                onDismissRequest = {},
                title = { Text("🎉 Game Over") },
                text = { Text("${winner!!.name} wins!") },
                confirmButton = {
                    Button(onClick = {
                        winner = null
                        viewModel.resetGame()
                    }) {
                        Text("OK")
                    }
                }
            )
        }
    }
}

