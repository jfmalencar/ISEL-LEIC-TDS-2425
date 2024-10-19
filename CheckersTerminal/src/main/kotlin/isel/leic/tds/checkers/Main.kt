package isel.leic.tds.checkers
import isel.leic.tds.checkers.model.Board
import isel.leic.tds.checkers.model.Board.*
import isel.leic.tds.checkers.ui.*

fun main() {
    var board = Board.startBoard(8)
    showBoard(board)
}