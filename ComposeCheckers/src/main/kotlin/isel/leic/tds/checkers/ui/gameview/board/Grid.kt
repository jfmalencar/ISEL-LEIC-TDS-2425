package isel.leic.tds.checkers.ui.gameview.board

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.*

const val CELL_SIDE = PIECE_SIZE

const val GRID_SIDE = CELL_SIDE * BOARD_DIM


@Composable
fun Grid(board: Board?, sidePlayer: Player? = Player.WHITE, selectedSquare: Square? = null, isTarget: (Square) -> Boolean = {false}, onClickCell: (Square) -> Unit) {
    Column(
        Modifier.size(GRID_SIDE.dp).background(Color.Black),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        repeat(BOARD_DIM) { row ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                repeat(BOARD_DIM) { col ->
                    val row = if (sidePlayer == Player.WHITE) row else BOARD_DIM - row - 1
                    val square = Square(
                        Row(row),
                        Column(col)
                    )
                    val piece = board?.let { it.places[square] }
                    Square(
                        piece,
                        Modifier.size(CELL_SIDE.dp).background(
                            if (square.black) Color.DarkGray
                            else Color.LightGray
                        ),
                        selectedSquare = if (selectedSquare == square) selectedSquare else null,
                        isTarget = isTarget(square),
                        onClick = { onClickCell(square) }
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun WhitePlayerGridPreview() {
    val board = Board().play("3a".toSquare(), "4b".toSquare())
    Grid(board, Player.WHITE) {}
}

@Composable
@Preview
fun BlackPlayerGridPreview() {
    val board = Board().play("3a".toSquare(), "4b".toSquare())
    Grid(board, Player.BLACK) {}
}
