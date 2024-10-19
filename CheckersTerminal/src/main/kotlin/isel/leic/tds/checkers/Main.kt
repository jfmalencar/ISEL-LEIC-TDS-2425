package isel.leic.tds.checkers
import isel.leic.tds.checkers.model.Board
import isel.leic.tds.checkers.model.Board.*
import isel.leic.tds.checkers.ui.*

fun main() {
    var board4 = Board.startBoard(4)
    var board6 = Board.startBoard(6)
    var board = Board.startBoard(8)
    showBoard(board4, 4)
    showBoard(board6, 6)
    showBoard(board, 8)
}