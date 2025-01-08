package isel.leic.tds.checkers.ui.gameview.rowcolumn

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.BOARD_DIM
import isel.leic.tds.checkers.model.Player
import isel.leic.tds.checkers.model.Row
import isel.leic.tds.checkers.ui.gameview.board.PIECE_SIZE
import isel.leic.tds.checkers.ui.gameview.TextBox

val EMPTY_COLUMN = List<Row?>(BOARD_DIM) { null }

@Composable
fun RowNumber(
    row: Row?,
    modifier: Modifier = Modifier
) {
    TextBox(
        row?.digit?.toString() ?: "",
        modifier.width(((2 * PIECE_SIZE) / 3).dp).height(PIECE_SIZE.dp),
        modifier
    )
}

@Composable
@Preview
fun RowNumberPreview() {
    RowNumber(Row(1), Modifier.background(Color.LightGray))
}

@Composable
fun RowNumberColumn(
    rows: List<Row?>,
    modifier: Modifier = Modifier,
    sidePlayer: Player? = Player.WHITE
) {
    val player = sidePlayer ?: Player.WHITE
    Column(modifier = modifier) {
        if (player != Player.WHITE) rows.reversed()
            .forEach { row ->
                RowNumber(
                    row,
                    modifier
                )
            }
        else rows
            .forEach { row ->
                RowNumber(
                    row,
                    modifier
                )
            }
    }
}

@Composable
@Preview
fun WhitePlayerRowNumberColumnPreview() {
    RowNumberColumn(
        listOf(
            Row(0),
            Row(1),
            Row(2),
            Row(3),
            Row(4),
            Row(5),
            Row(6),
            Row(7)
        ),
        Modifier.background(Color.LightGray),
        Player.WHITE
    )
    Modifier.background(Color.White)
}

@Composable
@Preview
fun BlackPlayerRowNumberColumnPreview() {
    RowNumberColumn(
        listOf(
            Row(0),
            Row(1),
            Row(2),
            Row(3),
            Row(4),
            Row(5),
            Row(6),
            Row(7)
        ),
        Modifier.background(Color.LightGray),
        Player.BLACK
    )
    Modifier.background(Color.White)
}

@Composable
@Preview
fun EmptyRowNumberColumnPreview() {
    RowNumberColumn(
        listOf<Row?> (
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null
        ),
        Modifier.background(Color.LightGray),
        Player.WHITE
    )
    Modifier.background(Color.White)
}