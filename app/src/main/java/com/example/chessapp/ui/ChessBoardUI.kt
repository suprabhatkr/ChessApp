package com.example.chessapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.chessapp.model.Board
import com.example.chessapp.model.Cell
import com.example.chessapp.model.CellColor
import com.example.chessapp.model.Position

@Composable
fun ChessBoardUI(viewModel: ChessViewModel) {
    val game = viewModel.gameState.value ?: return
    val selectedPos by viewModel.selectedPosition
    val validMoves by viewModel.validMoves

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .aspectRatio(1f)
    ) {
        for (row in 0..7) {
            Row(modifier = Modifier.weight(1f)) {
                for (col in 0..7) {
                    val position = Position(row, col)
                    val cell = game.board.getCell(position)
                    
                    val isSelected = selectedPos == position
                    val isValidMove = position in validMoves
                    
                    CellUI(
                        cell = cell,
                        isSelected = isSelected,
                        isValidMove = isValidMove,
                        onClick = { viewModel.onCellClicked(position) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun CellUI(
    cell: Cell,
    isSelected: Boolean,
    isValidMove: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (cell.color == CellColor.LIGHT) Color(0xFFEEEED2) else Color(0xFF769656)
    
    val borderColor = when {
        isSelected -> Color.Red
        isValidMove && cell.isOccupied() -> Color.Blue
        isValidMove -> Color.Yellow
        else -> Color.Transparent
    }

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .background(backgroundColor)
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(2.dp, borderColor)
                } else Modifier
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        cell.piece?.let { piece ->
            Image(
                painter = painterResource(id = piece.getIconRes()),
                contentDescription = "${piece.color} ${piece.javaClass.simpleName}",
                modifier = Modifier.fillMaxSize(0.8f)
            )
        }
    }
}
