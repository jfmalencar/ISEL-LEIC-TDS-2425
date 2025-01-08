package isel.leic.tds.checkers.ui.gameview.board

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.*
import isel.leic.tds.checkers.model.Piece

const val PIECE_SIZE = 50

@Composable
fun Piece(
    piece: Piece?,
    modifier: Modifier = Modifier.size(PIECE_SIZE.dp),
    selectedSquare: Square? = null,
    onClick: (() -> Unit)? = null
) {
    // TODO(): Fix the clickable modifier
    val mod = onClick?.let { modifier.clickable(onClick = it) } ?: modifier
    if (piece == null) {
        Box(mod)
    }
    else {
        val file = when (piece.player) {
            Player.WHITE -> "piece_w"
            Player.BLACK -> "piece_b"
        }
        Image(
            painter = painterResource(
                if (piece is Queen) file + "k.png"
                else "$file.png"
            ),
            contentDescription = file,
            modifier = selectedSquare?.let { mod.border(2.dp, Color.Red) } ?: mod
        )
    }
}

@Composable
@Preview
fun PieceViewTest() {
    Row(Modifier.background(color = Color.Blue)) {
        Piece(Pawn(Player.WHITE), onClick = {})
        Piece(Queen(Player.BLACK), onClick = {})
        Piece(Queen(Player.WHITE), onClick = {})
        Piece(Pawn(Player.BLACK), onClick = {})
    }
}