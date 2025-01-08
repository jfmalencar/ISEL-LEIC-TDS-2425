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

const val SIDE_PLAYER_SIZE = (PIECE_SIZE * 7) / 2

@Composable
fun SidePlayer(
    player: Player?,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    TextBox(
        player?.let { "You are: ${it.name}" } ?: "",
        modifier.height(PIECE_SIZE.dp).width(SIDE_PLAYER_SIZE.dp),
        modifier.width(SIDE_PLAYER_SIZE.dp),
        onClick
    )
}

@Composable
@Preview
fun PlayerViewTest() {
    Row(Modifier.background(color = Color.LightGray)) {
        SidePlayer(Player.WHITE)
        SidePlayer(Player.BLACK)
        SidePlayer(null)
    }
}

