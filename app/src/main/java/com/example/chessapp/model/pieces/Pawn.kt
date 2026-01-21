package com.example.chessapp.model.pieces

import com.example.chessapp.R
import com.example.chessapp.model.Board
import com.example.chessapp.model.ChessPiece
import com.example.chessapp.model.PieceColor
import com.example.chessapp.model.Position

class Pawn(color: PieceColor) : ChessPiece(color, 1) {
    override fun getPossibleMoves(board: Board, currentPosition: Position): List<Position> {
        val moves = mutableListOf<Position>()
        val direction = if (color == PieceColor.WHITE) -1 else 1
        
        // Basic forward move
        val nextRow = currentPosition.row + direction
        if (board.isValidPosition(Position(nextRow, currentPosition.col))) {
            if (!board.getCell(Position(nextRow, currentPosition.col)).isOccupied()) {
                moves.add(Position(nextRow, currentPosition.col))
                
                // Initial double move
                val initialRow = if (color == PieceColor.WHITE) 6 else 1
                if (currentPosition.row == initialRow) {
                    val doubleNextRow = nextRow + direction
                    if (board.isValidPosition(Position(doubleNextRow, currentPosition.col)) &&
                        !board.getCell(Position(doubleNextRow, currentPosition.col)).isOccupied()) {
                        moves.add(Position(doubleNextRow, currentPosition.col))
                    }
                }
            }
        }
        
        // Captures
        val captureCols = listOf(currentPosition.col - 1, currentPosition.col + 1)
        for (col in captureCols) {
            val pos = Position(nextRow, col)
            if (board.isValidPosition(pos)) {
                val cell = board.getCell(pos)
                if (cell.isOccupied() && cell.piece?.color != this.color) {
                    moves.add(pos)
                }
            }
        }
        
        return moves
    }

    override fun getIconRes(): Int {
        return if (color == PieceColor.WHITE) R.drawable.ic_white_pawn else R.drawable.ic_black_pawn
    }
}
