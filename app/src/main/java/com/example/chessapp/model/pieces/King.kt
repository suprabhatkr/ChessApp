package com.example.chessapp.model.pieces

import com.example.chessapp.R
import com.example.chessapp.model.Board
import com.example.chessapp.model.ChessPiece
import com.example.chessapp.model.PieceColor
import com.example.chessapp.model.Position

class King(color: PieceColor) : ChessPiece(color, 0) {
    override fun getPossibleMoves(board: Board, currentPosition: Position): List<Position> {
        val moves = mutableListOf<Position>()
        val offsets = listOf(
            Pair(-1, -1), Pair(-1, 0), Pair(-1, 1),
            Pair(0, -1),              Pair(0, 1),
            Pair(1, -1),  Pair(1, 0),  Pair(1, 1)
        )

        for (offset in offsets) {
            val nextPos = Position(currentPosition.row + offset.first, currentPosition.col + offset.second)
            if (board.isValidPosition(nextPos)) {
                val cell = board.getCell(nextPos)
                if (!cell.isOccupied() || cell.piece?.color != this.color) {
                    moves.add(nextPos)
                }
            }
        }
        return moves
    }

    override fun getIconRes(): Int {
        return if (color == PieceColor.WHITE) R.drawable.ic_white_king else R.drawable.ic_black_king
    }
}
