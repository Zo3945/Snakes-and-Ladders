package com.example.myapplication

fun positionToCoordinates(position: Int): Pair<Int, Int> {
    val row = (position - 1) / 10
    val col = (position - 1) % 10
    return if (row % 2 == 0) {
        col to 9 - row
    } else {
        9 - col to 9 - row
    }
}

fun coordinatesToPosition(x: Int, y: Int): Int {
    val row = 9 - y
    return if (row % 2 == 0) {
        row * 10 + x + 1
    } else {
        row * 10 + (9 - x) + 1
    }
}
