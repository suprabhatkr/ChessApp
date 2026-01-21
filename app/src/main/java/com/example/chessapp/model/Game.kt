package com.example.chessapp.model

import com.example.chessapp.model.pieces.*

class Game(val player1: Player, val player2: Player) {
    val board: Board = Board()
    var currentTurn: Player = if (player1.color == PieceColor.WHITE) player1 else player2
    
    init {
        setupBoard()
    }

    private fun setupBoard() {
        // Initialize pieces for both players and place them on the board
        setupPieces(PieceColor.WHITE, 7, 6)
        setupPieces(PieceColor.BLACK, 0, 1)
    }

    private fun setupPieces(color: PieceColor, mainRow: Int, pawnRow: Int) {
        val pieces = listOf(
            Rook(color), Knight(color), Bishop(color), Queen(color),
            King(color), Bishop(color), Knight(color), Rook(color)
        )

        for (col in 0..7) {
            board.cells[pawnRow][col].piece = Pawn(color)
            board.cells[mainRow][col].piece = pieces[col]
        }
    }

    fun switchTurn() {
        currentTurn = if (currentTurn == player1) player2 else player1
    }

    fun makeMove(from: Position, to: Position): Boolean {
        val fromCell = board.getCell(from)
        val toCell = board.getCell(to)
        val piece = fromCell.piece ?: return false

        if (piece.color != currentTurn.color) return false

        val possibleMoves = piece.getPossibleMoves(board, from)
        if (to in possibleMoves) {
            if (toCell.isOccupied()) {
                val capturedPiece = toCell.piece
                capturedPiece?.isCaptured = true
                currentTurn.score += capturedPiece?.points ?: 0
            }
            toCell.piece = piece
            fromCell.piece = null
            switchTurn()
            return true
        }
        return false
    }
}
