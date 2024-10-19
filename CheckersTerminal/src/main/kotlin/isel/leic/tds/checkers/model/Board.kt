package isel.leic.tds.checkers.model

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8
const val BOARD_CELLS = BOARD_DIM * BOARD_DIM

class Board private constructor(val size: Int = BOARD_DIM, val places: Map<Square, Piece?> = startBoard(size)) {


    init {
        startBoard(size)
    }

    companion object {
        fun startBoard(size: Int): Map<Square, Piece?> {
        val numPieces = when (BOARD_DIM) {
            4 -> 2
            6 -> 6
            8 -> 12
            10 -> 20
            else -> 12
        }

        val board = mutableMapOf<Square, Piece?>()
        for (square in Square.values) {
            board[square] = null
        }

        val rowsPerPlayer = numPieces / (size / 2)

        for (square in Square.values.takeLast(2 * numPieces)) {
            if (square.black) board[square] = Piece(PieceType.PAWN, PieceColor.WHITE)
        }

        for (square in Square.values.take(2 * numPieces)) {
            if (square.black) board[square] = Piece(PieceType.PAWN, PieceColor.BLACK)
        }

        return board
    }
    }


//
//        // Posiciona peças brancas nas primeiras três linhas
//        var i = 0
//        for (whitePiece in Square.values)
//            if (whitePiece.black) {
//                places[whitePiece] = Piece(PieceType.M
//
//        // Posiciona peças pretas nas últimas três linhas
//        for (row in Row.values.take(3)) {
//            for (column in Column.values) {
//                val square = Square(row, column)
//                if (square.black) {
//                    places[square] = Piece(PieceType.MAN, PieceColor.BLACK)
//                }
//            }
//        }
//    }
//}
}
