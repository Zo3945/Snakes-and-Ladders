package com.example.myapplication

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun GameBoard(
    board: Board,
    players: List<Player>,
    currentPlayerIndex: Int,
    onPlayerClick: (Int) -> Unit,
    onRollDice: () -> Unit
) {
    val density = LocalDensity.current
    var boardSizePx by remember { mutableStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .aspectRatio(1f)
                .onGloballyPositioned {
                    boardSizePx = with(density) { it.size.width.toFloat() }
                }
        ) {
            if (boardSizePx > 0f) {
                val tileSizePx = boardSizePx / 10f

                Canvas(modifier = Modifier.fillMaxSize()) {
                    fun tileToOffset(tile: Int): Offset {
                        val row = 9 - (tile - 1) / 10
                        val col = if (row % 2 == 0) (tile - 1) % 10 else 9 - (tile - 1) % 10
                        return Offset(
                            x = col * tileSizePx + tileSizePx / 2f,
                            y = row * tileSizePx + tileSizePx / 2f
                        )
                    }

                    // Draw grid lines
                    for (i in 1 until 10) {
                        val linePos = i * tileSizePx
                        drawLine(Color.Gray, Offset(linePos, 0f), Offset(linePos, boardSizePx), strokeWidth = 2f)
                        drawLine(Color.Gray, Offset(0f, linePos), Offset(boardSizePx, linePos), strokeWidth = 2f)
                    }

                    // Draw snakes
                    board.snakes.forEach { (head, tail) ->
                        drawLine(
                            color = Color.Red,
                            start = tileToOffset(head),
                            end = tileToOffset(tail),
                            strokeWidth = 8f,
                            cap = StrokeCap.Round
                        )
                    }

                    // Draw ladders
                    board.ladders.forEach { (start, end) ->
                        drawLine(
                            color = Color.Green,
                            start = tileToOffset(start),
                            end = tileToOffset(end),
                            strokeWidth = 8f,
                            cap = StrokeCap.Round
                        )
                    }
                }

                // Draw player icons
                players.forEach { player ->
                    if (player.position in 1..100) {
                        val row = 9 - (player.position - 1) / 10
                        val col = if (row % 2 == 0) (player.position - 1) % 10 else 9 - (player.position - 1) % 10
                        val offsetX = (col * tileSizePx).roundToInt()
                        val offsetY = (row * tileSizePx).roundToInt()

                        Image(
                            painter = painterResource(id = player.iconRes),
                            contentDescription = "Player ${player.name}",
                            modifier = Modifier
                                .size(with(density) { tileSizePx.toDp() })
                                .offset { IntOffset(offsetX, offsetY) },
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }
        }

        Button(
            onClick = onRollDice,
            modifier = Modifier
                .padding(top = 16.dp)
        ) {
            Text(text = "Roll Dice")
        }
    }
}
