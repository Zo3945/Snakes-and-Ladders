package com.example.myapplication

object PlayerIconProvider {
    private val iconMap = mapOf(
        1 to R.drawable.player_1,
        2 to R.drawable.player_2,
        3 to R.drawable.player_3,
        4 to R.drawable.player_4,
        5 to R.drawable.player_5,
        6 to R.drawable.player_6,
        7 to R.drawable.player_7,
        8 to R.drawable.player_8,
        9 to R.drawable.player_9,
        10 to R.drawable.player_10,
    )

    fun getIconForPlayer(playerId: Int): Int {
        return iconMap[playerId] ?: R.drawable.player_1
    }
}