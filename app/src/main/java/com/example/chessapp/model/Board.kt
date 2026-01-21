package com.example.chessapp.model

class Board {
    val cells: Array<Array<Cell>> = Array(8) { row ->
        Array(8) { col ->
            val cellColor = if ((row + col) % 2 == 0) CellColor.LIGHT else CellColor.DARK
            Cell(Position(row, col), color = cellColor)
        }
    }

    fun getCell(position: Position): Cell {
        return cells[position.row][position.col]
    }

    fun isValidPosition(position: Position): Boolean {
        return position.row in 0..7 && position.col in 0..7
    }
}
