package com.example.chessapp.model

import com.example.chessapp.R

abstract class ChessPiece(
    val color: PieceColor,
    val points: Int
) {
    var isCaptured: Boolean = false

    abstract fun getPossibleMoves(board: Board, currentPosition: Position): List<Position>
    
    abstract fun getIconRes(): Int

    fun onPieceClicked() {
        // Logic for when a piece is clicked can be handled here or in the UI layer
    }
}
