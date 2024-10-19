package isel.leic.tds.checkers.model

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8
const val BOARD_CELLS = BOARD_DIM * BOARD_DIM

class Board private constructor(
    val size: Int = BOARD_DIM,
    val places: Map<Square, Piece?> = emptyBoard(size)) {

    companion object {
        // Função para criar um tabuleiro vazio (inicialmente todas as casas são nulas)
        fun emptyBoard(size: Int): Map<Square, Piece?> {
            val board = mutableMapOf<Square, Piece?>()
            for (square in Square.values) {
                board[square] = null
            }
            return board
        }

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

        for (square in Square.values.takeLast(2 * numPieces)) {
            if (square.black) board[square] = Piece(PieceType.PAWN, PieceColor.WHITE)
        }

        for (square in Square.values.take(2 * numPieces)) {
            if (square.black) board[square] = Piece(PieceType.PAWN, PieceColor.BLACK)
        }

        return board
    }
    }
}


