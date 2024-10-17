package isel.leic.tds.checkers.model.Board
import isel.leic.tds.checkers.model.*


const val BOARD_DIM = 8

class Board {
    val grid: MutableMap<Square, Piece?> = mutableMapOf()

    init {
        for (row in Row.values) {
            for (column in Column.values) {
                val square = Square(row, column)
                grid[square] = null
            }
        }
        startBoard()
    }

    private fun startBoard() {
        // Posiciona peças brancas nas primeiras três linhas
        for (row in Row.values.takeLast(3)) {
            for (column in Column.values) {
                val square = Square(row, column)
                if (square.black) {
                    grid[square] = Piece(PieceType.MAN, PieceColor.WHITE)
                }
            }
        }
        // Posiciona peças pretas nas últimas três linhas
        for (row in Row.values.take(3)) {
            for (column in Column.values) {
                val square = Square(row, column)
                if (square.black) {
                    grid[square] = Piece(PieceType.MAN, PieceColor.BLACK)
                }
            }
        }
    }
}
