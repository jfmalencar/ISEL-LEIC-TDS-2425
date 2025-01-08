package isel.leic.tds.checkers.ui.alertdialogs

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.material.AlertDialog
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.Player
import isel.leic.tds.checkers.model.Score
import isel.leic.tds.checkers.ui.gameview.TextBox
import isel.leic.tds.checkers.ui.gameview.board.PIECE_SIZE

@Composable
fun ScoreView(score: Score, onClose: () -> Unit) =
    AlertDialog(
        onDismissRequest = onClose,
        confirmButton = {
            TextButton(onClick = onClose) {
                Text("Close")
            }
        },
        text = {
            ScoreViewContent(score)
        },
        title = {
            Text("Scores", style = MaterialTheme.typography.h4)
        }
    )

@Composable
private fun ScoreViewContent(score: Score) = Row(
    horizontalArrangement = Arrangement.SpaceBetween,
    modifier = Modifier.fillMaxWidth()
) {
    val mod = Modifier.width((PIECE_SIZE.dp * 4)/3).height(PIECE_SIZE.dp)
    Column(horizontalAlignment = Alignment.Start) {
        Player.entries.forEach() {
            Row {
                TextBox(
                    it.name,
                    mod,
                    Modifier
                )
                TextBox("--  ${score[it]}", mod, Modifier)
            }
        }
        Row {
            TextBox("DRAW", mod, Modifier)
            TextBox("--  ${score[null]}", mod, Modifier)
        }
    }

}

@Composable
@Preview
fun ScoreViewContentPreview() {
    val score = mapOf(
        Player.BLACK to 3,
        Player.WHITE to 2,
        null to 1
    )
    ScoreViewContent(score)
}
