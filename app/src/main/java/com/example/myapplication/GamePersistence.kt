package com.example.myapplication

import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

object GamePersistence {

    private val json = Json { ignoreUnknownKeys = true }

    fun encodeBoard(board: Board): String {
        return json.encodeToString(board)
    }

    fun decodeBoard(jsonString: String): Board {
        return json.decodeFromString(jsonString)
    }

    fun encodeBoards(boards: List<Board>): List<String> {
        return boards.map { encodeBoard(it) }
    }

    fun decodeBoards(jsonList: List<String>): List<Board> {
        return jsonList.map { decodeBoard(it) }
    }
}
