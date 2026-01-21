package com.example.chessapp.model

data class Cell(
    val position: Position,
    var piece: ChessPiece? = null,
    val color: CellColor
) {
    fun isOccupied(): Boolean = piece != null
    
    // In a real Android app, 'clickable' would be handled in the UI layer (Compose/View),
    // but we can store state or listeners here if following a specific pattern.
    var onClick: (() -> Unit)? = null
}

enum class CellColor {
    LIGHT, DARK
}
