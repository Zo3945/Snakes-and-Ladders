package com.example.myapplication

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp

@Composable
fun BoardPreview(board: Board, modifier: Modifier = Modifier) {
    val tileSize = 20.dp
    val boardSize = tileSize * 10

    Box(
        modifier = modifier
            .size(boardSize)
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val tilePx = size.width / 10f

            fun tileToOffset(tile: Int): Offset {
                val row = 9 - (tile - 1) / 10
                val col = if (row % 2 == 0) (tile - 1) % 10 else 9 - (tile - 1) % 10
                return Offset(
                    x = col * tilePx + tilePx / 2f,
                    y = row * tilePx + tilePx / 2f
                )
            }

            // Draw grid
            for (i in 0..10) {
                drawLine(
                    color = Color.LightGray,
                    start = Offset(i * tilePx, 0f),
                    end = Offset(i * tilePx, size.height),
                    strokeWidth = 1f
                )
                drawLine(
                    color = Color.LightGray,
                    start = Offset(0f, i * tilePx),
                    end = Offset(size.width, i * tilePx),
                    strokeWidth = 1f
                )
            }

            // Draw snakes
            board.snakes.forEach { (head, tail) ->
                drawLine(
                    color = Color.Red,
                    start = tileToOffset(head),
                    end = tileToOffset(tail),
                    strokeWidth = 6f,
                    cap = StrokeCap.Round
                )
            }

            // Draw ladders
            board.ladders.forEach { (start, end) ->
                drawLine(
                    color = Color.Green,
                    start = tileToOffset(start),
                    end = tileToOffset(end),
                    strokeWidth = 6f,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
