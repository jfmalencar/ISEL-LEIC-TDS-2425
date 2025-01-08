package isel.leic.tds.checkers.ui.gameview

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import isel.leic.tds.checkers.ui.gameview.board.GRID_SIDE
import isel.leic.tds.checkers.ui.gameview.status.STATUS_BAR_SIZE

@Composable
fun Waiting() = CircularProgressIndicator(
    Modifier.size(GRID_SIDE.dp).padding((STATUS_BAR_SIZE/2).dp),
    strokeWidth = (STATUS_BAR_SIZE / 2).dp,
    strokeCap = StrokeCap.Round,
    color = Color.Cyan
)
