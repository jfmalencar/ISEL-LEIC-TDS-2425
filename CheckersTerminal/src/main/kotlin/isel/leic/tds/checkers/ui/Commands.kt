package isel.leic.tds.checkers.ui
import isel.leic.tds.checkers.model.*
import isel.leic.tds.checkers.model.Board.Companion.play
import isel.leic.tds.checkers.model.Board.Companion.startBoard

data class LineCommand(val name: String, val args: List<String>)


abstract class Command(val synthax: String = ""){
    open fun execute(args: List<String>, board: Map<Square, Piece?>?): Map<Square, Piece?>? = board
    open val isExit: Boolean get() = false
}

object PlayCommand: Command("<position>"){
    override fun execute(args: List<String>, board: Map<Square, Piece?>?): Map<Square, Piece?>? {
        checkNotNull(board){"No board to play on"}
        require(args.isNotEmpty()){"No position specified"}
        val currentPos = args[0].toSquareOrNull()
        val wantedPos = args[1].toSquareOrNull()
        requireNotNull(currentPos){"Invalid position: ${args[0]}"}
        requireNotNull(wantedPos){"Invalid position: ${args[1]}"}
        val piece = requireNotNull(board[currentPos]){"No piece at $currentPos"}

        require(piece.canMove(board, currentPos, wantedPos)){"Cannot move $piece from $currentPos to $wantedPos"}

        return board.play(currentPos, wantedPos)
    }
}

fun getCmds()=mapOf(
    "PLAY" to PlayCommand,
    "EXIT" to object :Command() {
        override val isExit: Boolean get() = true
    },
    "START" to object :Command() {
        override fun execute(args: List<String>, board: Map<Square, Piece?>?): Map<Square, Piece?>? {
            return startBoard(BOARD_DIM)
        }
    },
    "GRID" to object :Command() {
        override fun execute(args: List<String>, board: Map<Square, Piece?>?): Map<Square, Piece?>? {
            checkNotNull(board){"No board to show"}
            showBoard(board, BOARD_DIM)
            return board
        }
    },
    "REFRESH" to object :Command() {
        override fun execute(args: List<String>, board: Map<Square, Piece?>?): Map<Square, Piece?>? {
            checkNotNull(board){"No board to refresh"}
            /* TODO */
            return board
        }
    }
)

tailrec fun readCommand(): LineCommand {
    print("> ")
    val words = readln().trim().uppercase().split(' ')
    return if (words.isNotEmpty() && words.first().isNotBlank())
        LineCommand(words[0], words.drop(1))
    else readCommand()
}

