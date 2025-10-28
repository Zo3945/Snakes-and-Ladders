package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.SnakesAndLaddersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val viewModel: GameViewModel = viewModel()
            val isGameStarted by viewModel.isGameStarted.collectAsState()

            // Load saved boards once on startup
            LaunchedEffect(Unit) {
                viewModel.loadBoards(applicationContext)
            }

            SnakesAndLaddersTheme {
                if (isGameStarted) {
                    GameScreen(viewModel)
                } else {
                    IntroScreen(viewModel)
                }
            }
        }
    }
}
