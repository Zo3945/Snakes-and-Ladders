package com.example.myapplication

object BoardGenerator {
    fun generateBoards(): List<Board> {
        return listOf(
            Board(
                snakes = mapOf(17 to 7, 54 to 34, 62 to 19, 98 to 79),
                ladders = mapOf(3 to 22, 6 to 25, 20 to 29, 57 to 76)
            ),
            Board(
                snakes = mapOf(16 to 6, 49 to 11, 47 to 26, 87 to 24),
                ladders = mapOf(2 to 38, 15 to 44, 22 to 58, 28 to 84)
            ),
            Board(
                snakes = mapOf(32 to 10, 36 to 6, 48 to 26, 88 to 67),
                ladders = mapOf(5 to 33, 14 to 56, 21 to 82, 42 to 95)
            ),
            Board(
                snakes = mapOf(27 to 1, 40 to 3, 43 to 18, 99 to 78),
                ladders = mapOf(4 to 14, 8 to 30, 19 to 38, 52 to 72)
            )
        )
    }
}
