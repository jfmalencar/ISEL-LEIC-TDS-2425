package isel.leic.tds.checkers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.window.*
import isel.leic.tds.checkers.ui.gameview.Waiting
import isel.leic.tds.checkers.ui.alertdialogs.StartGameNameEdit
import isel.leic.tds.checkers.ui.alertdialogs.ScoreView
import isel.leic.tds.checkers.ui.gameview.board.Grid
import isel.leic.tds.checkers.ui.gameview.rowcolumn.ColumnLetterLine
import isel.leic.tds.checkers.ui.gameview.rowcolumn.EMPTY_COLUMN
import isel.leic.tds.checkers.ui.gameview.rowcolumn.RowNumberColumn
import isel.leic.tds.checkers.ui.gameview.status.StatusBar
import isel.leic.tds.checkers.view_model.*

@Composable
fun FrameWindowScope.CheckersMenuBar(vm: CheckersViewModel, onExit: () -> Unit) = MenuBar{
    Menu("Game") {
        // TODO(): Replace with Project actions
        Item("Start", onClick = vm::startClash)
        Item("Refresh", enabled = vm.hasClash, onClick = vm::refresh)
        Item("Exit", onClick = onExit)
    }
    /*Menu("Clash") {
        Item("Start", onClick = vm::startClash)
        Item("Join", onClick = vm::joinClash)
    }*/
}

@Composable
private fun FrameWindowScope.TTTApp(vm: CheckersViewModel, onExit: ()->Unit) {
    CheckersMenuBar(vm, onExit = onExit)
    MaterialTheme{
        if (vm.showScore)
            ScoreView(vm.score, onClose = vm::disableScore)
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(Color.Red)) {
            ColumnLetterLine(vm.columns)
            Row {
                RowNumberColumn(vm.rows, sidePlayer = vm.sidePlayer)
                Grid(vm.board, vm.sidePlayer, vm.selectedSquare, onClickCell = { pos -> vm.clickSquare(pos) })
                RowNumberColumn(EMPTY_COLUMN, sidePlayer = vm.sidePlayer)
            }
            StatusBar(vm.gameName, vm.board, vm.sidePlayer)
        }
        vm.startAction?.let {
            StartGameNameEdit(onCancel = vm::cancelAction, onAction = vm::performAction)
        }
        vm.message?.let { //Message(it, onOk = vm::hideMessage) }
            if (vm.isWaiting) Waiting()
        }
    }
}

fun main() = application {
    val scope = rememberCoroutineScope()
    val vm = remember { CheckersViewModel(scope) }
    val onExit = { vm.exit(); exitApplication() }
    Window(
        onCloseRequest = onExit,
        title = "TDS Checkers",
        state = rememberWindowState(size = DpSize.Unspecified)
    ) {
        TTTApp(vm, onExit = onExit)
    }
}

