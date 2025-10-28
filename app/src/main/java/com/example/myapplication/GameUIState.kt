package com.example.myapplication

data class GameUiState(
    val players: List<Player> = emptyList(),
    val currentPlayerIndex: Int = 0,
    val board: Board? = null,
    val isGameStarted: Boolean = false,
    val lastDiceRoll: Int = 1,
    val showWinDialog: Boolean = false,
    val winnerName: String = "",
    val selectedBoardIndex: Int = -1,
    val savedBoards: List<Board> = emptyList()
)
