package com.example.chessapp.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.chessapp.model.*

class ChessViewModel : ViewModel() {
    private val _gameState = mutableStateOf<Game?>(null)
    val gameState: State<Game?> = _gameState

    private val _selectedPosition = mutableStateOf<Position?>(null)
    val selectedPosition: State<Position?> = _selectedPosition

    private val _validMoves = mutableStateOf<List<Position>>(emptyList())
    val validMoves: State<List<Position>> = _validMoves

    private val _updateTrigger = mutableStateOf(0)
    val updateTrigger: State<Int> = _updateTrigger

    fun startGame() {
        val player1 = Player("Player 1", PieceColor.WHITE)
        val player2 = Player("Player 2", PieceColor.BLACK)
        _gameState.value = Game(player1, player2)
        _selectedPosition.value = null
        _validMoves.value = emptyList()
    }

    fun onCellClicked(position: Position) {
        val game = _gameState.value ?: return
        val currentSelected = _selectedPosition.value

        if (currentSelected == null) {
            // No piece selected yet, try to select one
            val cell = game.board.getCell(position)
            val piece = cell.piece
            if (piece != null && piece.color == game.currentTurn.color) {
                _selectedPosition.value = position
                _validMoves.value = piece.getPossibleMoves(game.board, position)
            }
        } else {
            // Piece is already selected
            if (position == currentSelected) {
                // Clicking the same piece deselects it
                deselect()
            } else if (position in _validMoves.value) {
                // Try to make a move
                val success = game.makeMove(currentSelected, position)
                if (success) {
                    deselect()
                    _updateTrigger.value += 1
                }
            } else {
                // Clicked elsewhere, check if it's another piece of the same color
                val cell = game.board.getCell(position)
                val piece = cell.piece
                if (piece != null && piece.color == game.currentTurn.color) {
                    _selectedPosition.value = position
                    _validMoves.value = piece.getPossibleMoves(game.board, position)
                } else {
                    deselect()
                }
            }
        }
    }

    private fun deselect() {
        _selectedPosition.value = null
        _validMoves.value = emptyList()
    }
}
