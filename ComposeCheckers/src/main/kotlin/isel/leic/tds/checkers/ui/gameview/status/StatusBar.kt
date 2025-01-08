package isel.leic.tds.checkers.ui.gameview.status

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import isel.leic.tds.checkers.model.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import isel.leic.tds.checkers.ui.gameview.TextBox
import isel.leic.tds.checkers.ui.gameview.board.GRID_SIDE
import isel.leic.tds.checkers.ui.gameview.board.PIECE_SIZE

const val STATUS_BAR_SIZE = GRID_SIDE + (PIECE_SIZE * 4)/3


@Composable
fun StatusBar(gameName: Name?, board: Board?, you: Player?) {
    Row(
        modifier = Modifier.width(STATUS_BAR_SIZE.dp).background(color = Color.LightGray),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        if (board == null || gameName == null) TextBox("No Game Started", Modifier.width(STATUS_BAR_SIZE.dp).height(PIECE_SIZE.dp))
        else {
            TextBox(
                "Game: $gameName",
                Modifier.width((PIECE_SIZE.dp * 5)/2).height(PIECE_SIZE.dp),//.background(Color.Red),
                textModifier = Modifier,
                onClick = null
            )
            you?.let {
                SidePlayer(it, Modifier)//.background(Color.Yellow))
            }

            val (state, player) = when(board) {
                is BoardRun -> "Turn: " to board.turn
                is BoardWin -> "Winner: " to board.winner
            }
            TurnPlayer(state, player, modifier = Modifier)//.background(Color.Green))
        }
    }
}

@Composable
@Preview
fun StatusBarPreview() = StatusBar(Name("Teste"), Board(), Player.BLACK)
