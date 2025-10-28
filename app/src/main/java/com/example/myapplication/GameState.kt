package com.example.myapplication


data class GameBoard(
    val snakes: Map<Int, Int>,
    val ladders: Map<Int, Int>
)

data class GameState(
    val players: List<Player>,
    val board: GameBoard,
    var currentPlayerIndex: Int = 0,
    var winnerId: Int? = null
) {
    fun rollDice(): Int {
        return (1..6).random()
    }

    fun moveCurrentPlayer(): Int {
        val player = players[currentPlayerIndex]
        val diceRoll = rollDice()
        var newPosition = player.position + diceRoll

        // Bound the position to tile 100
        if (newPosition > 100) newPosition = 100

        // Apply snake or ladder
        newPosition = board.snakes[newPosition] ?: board.ladders[newPosition] ?: newPosition

        player.position = newPosition

        if (newPosition == 100) {
            winnerId = player.id
        } else {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size
        }

        return diceRoll
    }

    fun getPlayerPositions(): Map<Int, Int> {
        return players.associate { it.id to it.position }
    }
}
