package com.example.chessapp.model

data class Player(
    val name: String,
    val color: PieceColor,
    var score: Int = 0
) {
    val pieces: MutableList<ChessPiece> = mutableListOf()
}
