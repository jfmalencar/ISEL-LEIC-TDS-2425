package isel.leic.tds.checkers.ui
import isel.leic.tds.checkers.model.*



class Command(
    val synthax: String = "",
    val isTerminate: Boolean = false,
    val execute: (args: List<String>, clash: Clash) -> Clash = { _, clash -> clash }
)

private val PlayCommand = Command("<cur_position> <next_position>") { args, clash ->
    require(args.size == 2) { "Missing position" }
    val currentPos = requireNotNull(args[0].toSquareOrNull()) { "Invalid position: ${args[0]}" }
    val wantedPos = requireNotNull(args[1].toSquareOrNull()) { "Invalid position: ${args[1]}" }

    clash.play(currentPos, wantedPos)
}

private fun commandNoArgs(clashFunction: Clash.()->Clash) = Command { _, clash -> clash.clashFunction() }

private fun commandWithName(clashFunction: Clash.(Name)->Clash) = Command("<name>") { args, clash ->
    require(args.isNotEmpty()) { "Missing name" }
    clash.clashFunction(Name(args[0]))
}

fun getCmds() = mapOf(
    "PLAY" to PlayCommand,
    "EXIT" to Command(isTerminate = true),
    "START" to commandWithName( Clash::startGame ),
    "GRID" to Command { _, clash -> clash.also {
        check(clash is ClashRun) { "There is no clash yet" }
        checkNotNull(clash.game.board) { "No board" }
        clash.game.board.show(clash.sidePlayer)
    } },
    "SCORE" to Command {_, clash -> clash.also { (it as? ClashRun)?.game?.showScore() } },
    "REFRESH" to commandNoArgs ( Clash::refresh ),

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
