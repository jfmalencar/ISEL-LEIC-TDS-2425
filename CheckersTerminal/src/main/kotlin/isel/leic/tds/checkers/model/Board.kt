package isel.leic.tds.checkers.model

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8
const val BOARD_CELLS = BOARD_DIM * BOARD_DIM

class Board {
    val grid: Map<Square, Piece?> = mapOf()

    init {
        for (row in Row.values) {
            for (column in Column.values) {
                val square = Square(row, column)
                 = null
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
