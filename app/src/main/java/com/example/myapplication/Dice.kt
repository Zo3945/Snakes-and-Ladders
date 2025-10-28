package com.example.myapplication

import kotlin.random.Random

object Dice {
    fun roll(): Int {
        return Random.nextInt(1, 7)
    }
}