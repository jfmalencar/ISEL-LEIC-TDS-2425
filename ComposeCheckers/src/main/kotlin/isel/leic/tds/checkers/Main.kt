package isel.leic.tds.checkers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.window.*
import isel.leic.tds.checkers.ui.alertdialogs.Message
import isel.leic.tds.checkers.ui.alertdialogs.onStartNameEdit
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
        Item("Start", onClick = vm::startClash)
        Item("Refresh", enabled = vm.hasClash, onClick = vm::refresh)
        Separator()
        Item("New board", enabled = vm.isSideTurn, onClick = vm::newBoard)
        Item("Score", enabled = vm.hasClash, onClick = vm::enableScore)
        Separator()
        Item("Exit", onClick = onExit)
    }
    Menu("Options") {
        CheckboxItem("Show Targets", checked = vm.showTargets, onCheckedChange = vm::toggleShowTargets)
        CheckboxItem("Auto-refresh", checked = vm.autoRefresh, onCheckedChange = vm::toggleAutoRefresh)
    }
}

@Composable
private fun FrameWindowScope.TTTApp(vm: CheckersViewModel, onExit: ()->Unit) {
    CheckersMenuBar(vm, onExit = onExit)
    MaterialTheme{
        if (vm.showScore)
            ScoreView(vm.score, onClose = vm::disableScore)
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(Color(0xffb5641c))) {
            ColumnLetterLine(vm.columns)
            Row {
                RowNumberColumn(vm.rows, sidePlayer = vm.sidePlayer)
                Grid(vm.board, vm.sidePlayer, vm.selectedSquare, vm::isTarget, onClickCell = { pos -> vm.clickSquare(pos) })
                RowNumberColumn(EMPTY_COLUMN, sidePlayer = vm.sidePlayer)
            }
            StatusBar(vm.gameName, vm.board, vm.sidePlayer, vm::isWaiting)
        }
        vm.startAction?.let {
            onStartNameEdit(onCancel = vm::cancelAction, onAction = vm::performAction)
        }
        vm.message?.let { Message(it, onOk = vm::hideMessage) }
    }
}

fun main() {
    application(exitProcessOnExit = false) {
        val scope = rememberCoroutineScope()
        val vm = remember { CheckersViewModel(scope) }
        val onExit = { vm.exit(); exitApplication() }
        Window(
            onCloseRequest = onExit,
            title = "TDS Checkers",
            state = rememberWindowState(size = DpSize.Unspecified),
            resizable = false,
            icon = painterResource("logotype.png")
        ) {
            TTTApp(vm, onExit = onExit)
        }
    }
}