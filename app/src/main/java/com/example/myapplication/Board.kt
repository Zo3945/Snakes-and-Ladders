package com.example.myapplication

import kotlin.random.Random
import kotlinx.serialization.Serializable

@Serializable
data class Board(
    val snakes: Map<Int, Int>,
    val ladders: Map<Int, Int>
)

fun generateRandomBoard(): Board {
    val snakeCount = 6
    val ladderCount = 6
    val occupiedPositions = mutableSetOf<Int>()

    fun generateSnake(): Pair<Int, Int> {
        while (true) {
            val head = Random.nextInt(11, 100)
            val tail = Random.nextInt(1, head - 1)
            if (head !in occupiedPositions && tail !in occupiedPositions && head != tail) {
                occupiedPositions.add(head)
                occupiedPositions.add(tail)
                return head to tail
            }
        }
    }

    fun generateLadder(): Pair<Int, Int> {
        while (true) {
            val start = Random.nextInt(1, 89)
            val end = Random.nextInt(start + 1, 100)
            if (start !in occupiedPositions && end !in occupiedPositions && start != end) {
                occupiedPositions.add(start)
                occupiedPositions.add(end)
                return start to end
            }
        }
    }

    val snakes = mutableMapOf<Int, Int>()
    val ladders = mutableMapOf<Int, Int>()

    repeat(snakeCount) {
        val (head, tail) = generateSnake()
        snakes[head] = tail
    }

    repeat(ladderCount) {
        val (start, end) = generateLadder()
        ladders[start] = end
    }

    return Board(snakes = snakes, ladders = ladders)
}

fun generateMultipleBoards(count: Int = 4): List<Board> {
    val boards = mutableListOf<Board>()
    repeat(count) {
        boards.add(generateRandomBoard())
    }
    return boards
}
