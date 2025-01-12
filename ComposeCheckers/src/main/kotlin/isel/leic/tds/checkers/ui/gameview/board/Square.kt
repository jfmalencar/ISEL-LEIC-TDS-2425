package isel.leic.tds.checkers.ui.gameview.board

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.*
import isel.leic.tds.checkers.model.Piece

const val PIECE_SIZE = 50

@Composable
fun Square(
    piece: Piece?,
    modifier: Modifier = Modifier.size(PIECE_SIZE.dp),
    selectedSquare: Square? = null,
    isTarget: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    // TODO(): Fix the clickable modifier
    val mod = onClick?.let { modifier.clickable(onClick = it) } ?: modifier
    Box(mod) {
        piece?.let {
            val file = when (it.player) {
                Player.WHITE -> "piece_w"
                Player.BLACK -> "piece_b"
            }
            Image(
                painter = painterResource(
                    if (it is Queen) file + "k.png"
                    else "$file.png"
                ),
                contentDescription = file,
                modifier = selectedSquare?.let { mod.border(2.dp, Color.Red) } ?: mod
            )
        }
        if (isTarget) {
            Canvas(modifier = mod) {
                drawCircle(
                    color = Color.Green,
                    radius = PIECE_SIZE / (2f * 2),
                    center = Offset(PIECE_SIZE / 2f, PIECE_SIZE / 2f)
                )
            }
        }
    }
}

@Composable
@Preview
fun SquareViewTest() {
    Row(Modifier.background(color = Color.Gray)) {
        Square(Pawn(Player.WHITE), onClick = {})
        Square(Queen(Player.BLACK), onClick = {})
        Square(Queen(Player.WHITE), onClick = {})
        Square(Pawn(Player.BLACK), isTarget = true, onClick = {})
        Square(null, isTarget = true, onClick = {})
    }
}