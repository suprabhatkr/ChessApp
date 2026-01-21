package com.example.chessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chessapp.model.PieceColor
import com.example.chessapp.ui.ChessBoardUI
import com.example.chessapp.ui.ChessViewModel
import com.example.chessapp.ui.PlayerInfoUI
import com.example.chessapp.ui.theme.ChessAppTheme

class MainActivity : ComponentActivity() {
    private val viewModel: ChessViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChessAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        val game by viewModel.gameState
                        val updateTrigger by viewModel.updateTrigger

                        if (game == null) {
                            Button(onClick = { viewModel.startGame() }) {
                                Text("Start Game")
                            }
                        } else {
                            // Key for recomposition when state inside game changes
                            updateTrigger 

                            val topPlayer = if (game!!.player2.color == PieceColor.BLACK) game!!.player2 else game!!.player1
                            val bottomPlayer = if (game!!.player1.color == PieceColor.WHITE) game!!.player1 else game!!.player2

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                PlayerInfoUI(player = topPlayer)
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                Text(
                                    text = "Current Turn: ${game!!.currentTurn.name}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                ChessBoardUI(viewModel = viewModel)
                                Spacer(modifier = Modifier.height(16.dp))
                                PlayerInfoUI(player = bottomPlayer)
                            }
                        }
                    }
                }
            }
        }
    }
}
