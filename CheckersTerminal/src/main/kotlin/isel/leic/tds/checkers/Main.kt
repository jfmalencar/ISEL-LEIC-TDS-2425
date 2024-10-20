package isel.leic.tds.checkers
import isel.leic.tds.checkers.model.BOARD_DIM
import isel.leic.tds.checkers.model.Board
import isel.leic.tds.checkers.ui.*

fun main() {
    var board = Board.startBoard(BOARD_DIM)
    val cmds = getCmds()
    while (true) {
        val (name, args) = readCommand()
        val cmd = cmds[name] ?: error("Unknown command: $name")
        try {
            board = cmd.execute(args, board) ?: board // O novo estado do tabuleiro é retornado por execute()
            if (cmd.isExit) break
            showBoard(board, BOARD_DIM)
        } catch (e: IllegalArgumentException){
            println("Invalid command: ${e.message}")
        } catch (e: IllegalStateException){
            println(e.message)
        }
    }
}
