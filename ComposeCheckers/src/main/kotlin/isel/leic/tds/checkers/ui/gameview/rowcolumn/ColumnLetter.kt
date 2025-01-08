package isel.leic.tds.checkers.ui.gameview.rowcolumn

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.Column
import isel.leic.tds.checkers.ui.gameview.board.PIECE_SIZE
import isel.leic.tds.checkers.ui.gameview.TextBox

@Composable
fun ColumnLetter(
    column: Column?,
    modifier: Modifier = Modifier
) {
    TextBox(
        column?.symbol?.toString() ?: "",
        modifier.width(PIECE_SIZE.dp).height(((2 * PIECE_SIZE) / 3).dp),
        modifier
    )
}

@Composable
@Preview
fun ColumnLetterPreview() {
    ColumnLetter(Column(1), Modifier.background(Color.LightGray))
}

@Composable
fun ColumnLetterLine(
    columns: List<Column?>,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        columns.forEach { column ->
            ColumnLetter(
                column,
                modifier
            )
        }
    }
}

@Composable
@Preview
fun ColumnLetterLinePreview() {
    ColumnLetterLine(
        listOf(
            Column(0),
            Column(1),
            Column(2),
            Column(3),
            Column(4),
            Column(5),
            Column(6),
            Column(7)
        ),
        Modifier.background(Color.LightGray)
    )
    Modifier.background(Color.White)
}