package isel.leic.tds.checkers.ui
import isel.leic.tds.checkers.model.*



abstract class Command(val synthax: String = "") {
    open fun execute(args: List<String>, board: Board?): Board? = board
    open val isExit: Boolean get() = false
}

object PlayCommand: Command("<cur_position> <next_position>") {
    override fun execute(args: List<String>, board: Board?): Board {
        checkNotNull(board) { "No board to play on" }
        require(args.isNotEmpty()) { "No position specified" }
        val currentPos = args[0].toSquareOrNull()
        val wantedPos = args[1].toSquareOrNull()
        requireNotNull(currentPos) { "Invalid position: ${args[0]}" }
        requireNotNull(wantedPos) { "Invalid position: ${args[1]}" }
        val piece = requireNotNull(board[currentPos]) { "No piece at $currentPos" }

        require(piece.canMove(board, currentPos, wantedPos) || piece.canCapture(board, currentPos, wantedPos)) { "Cannot move ${piece.player.symbol} from $currentPos to $wantedPos" }

        return board.play(currentPos, wantedPos)

    }
}

fun getCmds() = mapOf(
    "PLAY" to PlayCommand,
    "EXIT" to object : Command() {
        override val isExit: Boolean get() = true
    },
    "START" to object : Command() {
        override fun execute(args: List<String>, board: Board?): Board {
            return startBoard()
        }
    },
    "GRID" to object : Command() {
        override fun execute(args: List<String>, board: Board?): Board? {
            checkNotNull(board) { "No board to show" }
            showBoard(board, BOARD_DIM)
            return board
        }
    },
    /** TODO: Implementar
     * Comando REFRESH;
     * Interface de leitura e escrita do ficheiro do jogo;
     * Alterar o main para permitir continuar um jogo (CONTINUE); <- Modo Multiplayer em duas execuções diferentes

        "REFRESH" to object : Command() {
            override fun execute(args: List<String>, board: Board?): Board? {
                checkNotNull(board) { "No board to refresh" }
                // IMPLEMENTAR
                return board
            }
        }

        "CONTINUE" to object : Command() {
            override fun execute(args: List<String>, board: Board?): Board? {
                // IMPLEMENTAR
                return board
            }
        }
    */
)
