package isel.leic.tds.checkers.ui.gameview.status

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.model.Player
import isel.leic.tds.checkers.ui.gameview.board.PIECE_SIZE
import isel.leic.tds.checkers.ui.gameview.TextBox

const val TURN_PLAYER_SIZE = (PIECE_SIZE * 25) / 8

@Composable
fun TurnPlayer(
    state: String,
    player: Player?,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    TextBox(
        player?.let { state + it.name } ?: "",
        modifier.height(PIECE_SIZE.dp).width(TURN_PLAYER_SIZE.dp),
        modifier.width(TURN_PLAYER_SIZE.dp),
        onClick
    )
}

@Composable
@Preview
fun TurnViewTest() {
    Row(Modifier.background(color = Color.LightGray)) {
        TurnPlayer("Turn: ", Player.WHITE)
        TurnPlayer("Winner: ", Player.BLACK)
        TurnPlayer("Turn: ", null)
    }
}

