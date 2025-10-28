package com.example.myapplication

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

class GameViewModel : ViewModel() {

    private val _playerCount = MutableStateFlow(0)
    val playerCount: StateFlow<Int> = _playerCount

    private val _players = MutableStateFlow<List<Player>>(emptyList())
    val players: StateFlow<List<Player>> = _players

    private val _currentPlayerIndex = MutableStateFlow(0)
    val currentPlayerIndex: StateFlow<Int> = _currentPlayerIndex

    private val _isGameStarted = MutableStateFlow(false)
    val isGameStarted: StateFlow<Boolean> = _isGameStarted

    private val _selectedBoardIndex = MutableStateFlow(-1)
    val selectedBoardIndex: StateFlow<Int> = _selectedBoardIndex

    private val _savedBoards = MutableStateFlow<List<Board>>(emptyList())
    val savedBoards: StateFlow<List<Board>> = _savedBoards

    private val _lastDiceRoll = MutableStateFlow(1)
    val lastDiceRoll: StateFlow<Int> = _lastDiceRoll

    private val _currentBoard = MutableStateFlow<Board?>(null)
    val currentBoard: StateFlow<Board?> = _currentBoard

    private val _winner = MutableStateFlow<Player?>(null)
    val winner: StateFlow<Player?> = _winner


    fun setPlayerCount(count: Int) {
        val safeCount = count.coerceIn(2, 10) // ensures between 2 and 10 players
        _playerCount.value = safeCount
        _players.value = List(safeCount) { index ->
            Player(
                id = index,
                name = "Player ${index + 1}",
                iconRes = getPlayerIcon(index),
                position = 1
            )
        }
    }
    fun resetGame() {
        _isGameStarted.value = false
        _selectedBoardIndex.value = -1
        _currentBoard.value = null
        _players.value = emptyList()
        _currentPlayerIndex.value = 0
        _lastDiceRoll.value = 1
    }



    fun selectBoard(index: Int) {
        _selectedBoardIndex.value = index
    }

    fun startGame() {
        val board = _savedBoards.value.getOrNull(_selectedBoardIndex.value)
        if (board != null && _players.value.isNotEmpty()) {
            _currentBoard.value = board
            _currentPlayerIndex.value = 0
            _players.value = _players.value.map { it.copy(position = 1) }
            _isGameStarted.value = true
        }
    }

    fun rollDiceAndMove() {
        val roll = (1..6).random()
        _lastDiceRoll.value = roll

        val updatedPlayers = _players.value.toMutableList()
        val current = _currentPlayerIndex.value
        val currentPlayer = updatedPlayers[current]

        var newPos = currentPlayer.position + roll
        if (newPos > 100) newPos = currentPlayer.position

        val board = _currentBoard.value ?: return
        newPos = board.snakes[newPos] ?: board.ladders[newPos] ?: newPos

        updatedPlayers[current] = currentPlayer.copy(position = newPos)
        _players.value = updatedPlayers

        if (newPos == 100) {
            _winner.value = currentPlayer.copy(position = newPos)
            // Don't reset the game yet – wait for user to confirm
        } else {
            _currentPlayerIndex.value = (current + 1) % _players.value.size
        }
    }


    fun getPlayerIcon(index: Int): Int {
        return when (index) {
            0 -> R.drawable.player_1
            1 -> R.drawable.player_2
            2 -> R.drawable.player_3
            3 -> R.drawable.player_4
            4 -> R.drawable.player_5
            5 -> R.drawable.player_6
            6 -> R.drawable.player_7
            7 -> R.drawable.player_8
            8 -> R.drawable.player_9
            9 -> R.drawable.player_10
            else -> R.drawable.player_1
        }
    }

    fun loadBoards(context: Context) {
        viewModelScope.launch {
            BoardStorage.loadBoards(context).collect { encodedList ->
                val decodedBoards = encodedList.mapNotNull {
                    try {
                        Json.decodeFromString<Board>(it)
                    } catch (e: Exception) {
                        null
                    }
                }
                _savedBoards.value = decodedBoards
            }
        }
    }

    fun generateAndSaveBoard(context: Context) {
        viewModelScope.launch {
            val updatedBoards = _savedBoards.value.toMutableList()
            if (updatedBoards.size >= 4) return@launch

            val newBoard = generateRandomBoard()
            updatedBoards.add(newBoard)

            val encodedList = updatedBoards.map { Json.encodeToString(it) }
            BoardStorage.saveBoards(context, encodedList)

            _savedBoards.value = updatedBoards
        }
    }


    fun deleteBoard(index: Int, context: Context) {
        viewModelScope.launch {
            val updatedBoards = _savedBoards.value.toMutableList()
            if (index in updatedBoards.indices) {
                updatedBoards.removeAt(index)

                val encodedList = updatedBoards.map { Json.encodeToString(it) }
                BoardStorage.saveBoards(context, encodedList)

                _savedBoards.value = updatedBoards
                if (_selectedBoardIndex.value == index) {
                    _selectedBoardIndex.value = -1
                }
            }
        }
    }

}
