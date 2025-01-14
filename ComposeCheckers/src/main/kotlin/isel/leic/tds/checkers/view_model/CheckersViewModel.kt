package isel.leic.tds.checkers.view_model

import androidx.compose.runtime.*
import isel.leic.tds.storage.TextFileStorage
import isel.leic.tds.checkers.model.*
import isel.leic.tds.storage.MongoDriver
import isel.leic.tds.storage.MongoStorage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class Action(){
    START
}

const val USE_MONGO_STORAGE = true

class CheckersViewModel(private val scope: CoroutineScope) {
    // Model State
    private val driver = MongoDriver("Checkers")
    private val storageMongo = MongoStorage<Name,Game>("games", driver,GameSerializer)
    private val storageFile = TextFileStorage<Name, Game>("games", GameSerializer)
    private var clash by mutableStateOf(Clash(if (USE_MONGO_STORAGE) storageMongo else storageFile))

    val board: Board? get() = (clash as? ClashRun)?.game?.board
    val score get() = (clash as ClashRun).game.score
    val sidePlayer get() = (clash as? ClashRun)?.sidePlayer
    val hasClash get() = clash is ClashRun
    val isSideTurn get() = clash.isSideTurn
    val gameName get() = (clash as? ClashRun)?.name
    val columns get() = Column.values
    val rows get() = Row.values

    fun newBoard() = oper(Clash::newBoard)


    var selectedSquare: Square? by mutableStateOf(null)
        private set

    fun clickSquare(pos: Square) {
        if (!isSideTurn) return
        var square = selectedSquare
        val board = board
        if (board?.places?.get(pos)?.player == sidePlayer) {
            selectedSquare = pos
            calculateTargets(pos)
            square = null
        }
        square?.let {
            if(!pos.black) selectedSquare = null
            else play(it, pos)
            targets = null
        }
    }

    private fun play(from: Square, to: Square) = oper { play(from, to) }
        .also { selectedSquare = null; waitForOtherSide() }

    fun exit() {
        cancelWaiting()
        clash.exit()
        driver.close()
    }

    // View State
    var showScore by mutableStateOf(false)
        private set

    fun enableScore() {
        showScore = true
    }

    fun disableScore() {
        showScore = false
    }

    fun refresh() = oper(Clash::refresh)

    var startAction: Action? by mutableStateOf(null)
        private set

    fun startClash() {
        startAction = Action.START
    }

    fun cancelAction() {
        startAction = null
    }

    fun performAction(name: Name) {
        cancelWaiting()
        oper {
            when (startAction as Action) {
                Action.START -> clash.startGame(name)
            }
        }
        waitForOtherSide()
        startAction = null
    }

    var message: String? by mutableStateOf(null)
        private set

    fun hideMessage() {
        message = null
    }

    private fun oper(fx: Clash.() -> Clash) {
        try {
            clash = clash.fx()
        } catch (ex: Exception) {
            catchException(ex)
        }
    }

    private fun catchException(ex: Exception) {
        if (ex is IllegalStateException || ex is IllegalArgumentException) {
            message = ex.message
            if (ex is ClashNotFound) clash = Clash(clash.storage)
        } else throw ex
    }

    private var waitingJob by mutableStateOf<Job?>(null)
    val isWaiting get() = waitingJob != null

    private fun cancelWaiting() {
        waitingJob?.cancel()
        waitingJob = null
    }

    private fun waitForOtherSide() {
        if (isSideTurn) return
        if (!autoRefresh) return
        waitingJob = scope.launch {
            while (true) {
                delay(3000)
                try {
                    clash = clash.refresh()
                    if (isSideTurn) break
                } catch (ex: NoChangeException) { /* continue loop */
                } catch (ex: Exception) { catchException(ex); break }
            }
            waitingJob = null
        }
    }

    var autoRefresh by mutableStateOf(true)

    fun toggleAutoRefresh(newStatus: Boolean) {
        autoRefresh = newStatus
        if (newStatus) waitForOtherSide()
        else cancelWaiting()
    }

    var showTargets by mutableStateOf(true)

    fun toggleShowTargets(newStatus: Boolean) {
        showTargets = newStatus
    }

    private var targets by mutableStateOf(null as Set<Square>?)

    fun isTarget(square: Square): Boolean {
        if (!showTargets) return false
        val board = board ?: return false
        val selectedSquare = selectedSquare ?: return false
        return targets?.contains(square) ?: false
    }

    private fun calculateTargets(square: Square) {
        val board = board ?: return
        val selectedSquare = selectedSquare ?: return
        targets = board.places[selectedSquare]?.possibleTargets(board.places, selectedSquare)
    }

}
