package com.example.myapplication

import android.content.Context
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun IntroScreen(viewModel: GameViewModel) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val playerCount by viewModel.playerCount.collectAsState()
    val savedBoards by viewModel.savedBoards.collectAsState()
    val selectedBoardIndex by viewModel.selectedBoardIndex.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Select Number of Players")

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp), // constrained height to avoid disappearing buttons
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(9) { index ->  // 2 through 10 players (9 items)
                val playerCount = index + 2
                Button(onClick = { viewModel.setPlayerCount(playerCount) }) {
                    Text("$playerCount Players")
                }
            }
        }


        Spacer(modifier = Modifier.height(16.dp))

        Text("Saved Boards")

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(savedBoards) { index, board ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.selectBoard(index) }
                        .background(
                            if (index == selectedBoardIndex) Color.LightGray else Color.Transparent
                        )
                        .padding(8.dp)
                ) {
                    Text("Board ${index + 1}")
                    BoardPreview(board)

                    Button(
                        onClick = {
                            coroutineScope.launch {
                                viewModel.deleteBoard(index, context)
                            }
                        },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Delete")
                    }
                }
            }

            if (savedBoards.size < 4) {
                item {
                    Button(
                        onClick = {
                            coroutineScope.launch {
                                viewModel.generateAndSaveBoard(context)
                            }
                        }
                    ) {
                        Text("Generate New Board")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.startGame() },
            enabled = selectedBoardIndex >= 0 && playerCount > 0
        ) {
            Text("Start Game")
        }
    }
}

@Composable
fun BoardPreview(board: Board) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(8.dp)
    ) {
        val tileSize = size.minDimension / 10f

        fun tileToOffset(tile: Int): Offset {
            val row = 9 - (tile - 1) / 10
            val col = if (row % 2 == 0) (tile - 1) % 10 else 9 - (tile - 1) % 10
            return Offset(
                x = col * tileSize + tileSize / 2f,
                y = row * tileSize + tileSize / 2f
            )
        }

        board.snakes.forEach { (head, tail) ->
            drawLine(
                color = Color.Red,
                start = tileToOffset(head),
                end = tileToOffset(tail),
                strokeWidth = 5f,
                cap = StrokeCap.Round
            )
        }

        board.ladders.forEach { (start, end) ->
            drawLine(
                color = Color.Green,
                start = tileToOffset(start),
                end = tileToOffset(end),
                strokeWidth = 5f,
                cap = StrokeCap.Round
            )
        }
    }
}
