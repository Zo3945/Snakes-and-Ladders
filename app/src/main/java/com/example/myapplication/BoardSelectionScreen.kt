package com.example.myapplication

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp

@Composable
fun BoardSelectionScreen(
    boards: List<Board>,
    onBoardSelected: (Board) -> Unit,
    onGenerateBoard: () -> Unit,
    onDeleteBoard: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Select a Game Board", style = MaterialTheme.typography.titleLarge)

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(boards.size) { index ->
                BoardPreview(
                    board = boards[index],
                    onClick = { onBoardSelected(boards[index]) },
                    onDelete = { onDeleteBoard(index) }
                )
            }

            repeat(4 - boards.size) {
                item {
                    EmptyBoardSlot(onGenerateBoard = onGenerateBoard)
                }
            }
        }
    }
}

@Composable
fun BoardPreview(board: Board, onClick: () -> Unit, onDelete: () -> Unit) {
    Box(
        modifier = Modifier
            .size(120.dp)
            .clickable(onClick = onClick)
            .border(2.dp, Color.Black, RoundedCornerShape(8.dp))
            .padding(4.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            fun tileToOffset(tile: Int): Offset {
                val row = (tile - 1) / 10
                val col = if (row % 2 == 0) (tile - 1) % 10 else 9 - (tile - 1) % 10
                val tileSize = size.width / 10f
                return Offset(
                    x = col * tileSize + tileSize / 2f,
                    y = (9 - row) * tileSize + tileSize / 2f
                )
            }

            board.snakes.forEach { (start, end) ->
                drawLine(
                    color = Color.Red,
                    start = tileToOffset(start),
                    end = tileToOffset(end),
                    strokeWidth = 4f,
                    cap = StrokeCap.Round
                )
            }

            board.ladders.forEach { (start, end) ->
                drawLine(
                    color = Color.Green,
                    start = tileToOffset(start),
                    end = tileToOffset(end),
                    strokeWidth = 4f,
                    cap = StrokeCap.Round
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .background(Color.White, RoundedCornerShape(4.dp))
                .padding(2.dp)
        ) {
            Text("✕", color = Color.Red, style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.clickable { onDelete() })
        }
    }
}

@Composable
fun EmptyBoardSlot(onGenerateBoard: () -> Unit) {
    Box(
        modifier = Modifier
            .size(120.dp)
            .clickable(onClick = onGenerateBoard)
            .border(2.dp, Color.Gray, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text("+", style = MaterialTheme.typography.headlineMedium, color = Color.Gray)
    }
}
