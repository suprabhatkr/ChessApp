package com.example.chessapp.model.pieces

import com.example.chessapp.R
import com.example.chessapp.model.Board
import com.example.chessapp.model.ChessPiece
import com.example.chessapp.model.PieceColor
import com.example.chessapp.model.Position

class Queen(color: PieceColor) : ChessPiece(color, 9) {
    override fun getPossibleMoves(board: Board, currentPosition: Position): List<Position> {
        val moves = mutableListOf<Position>()
        val directions = listOf(
            Position(0, 1), Position(0, -1),
            Position(1, 0), Position(-1, 0),
            Position(1, 1), Position(1, -1),
            Position(-1, 1), Position(-1, -1)
        )

        for (dir in directions) {
            var nextPos = Position(currentPosition.row + dir.row, currentPosition.col + dir.col)
            while (board.isValidPosition(nextPos)) {
                val cell = board.getCell(nextPos)
                if (!cell.isOccupied()) {
                    moves.add(nextPos)
                } else {
                    if (cell.piece?.color != this.color) {
                        moves.add(nextPos)
                    }
                    break
                }
                nextPos = Position(nextPos.row + dir.row, nextPos.col + dir.col)
            }
        }
        return moves
    }

    override fun getIconRes(): Int {
        return if (color == PieceColor.WHITE) R.drawable.ic_white_queen else R.drawable.ic_black_queen
    }
}
