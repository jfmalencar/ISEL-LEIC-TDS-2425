package isel.leic.tds.checkers.model

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8
const val BOARD_CELLS = BOARD_DIM * BOARD_DIM

class Board private constructor(
    val size: Int = BOARD_DIM,
    val places: Map<Square, Piece?> = emptyBoard()
) {
    companion object {
        // Função para criar um tabuleiro vazio (inicialmente todas as casas são nulas)
        fun emptyBoard(): Map<Square, Piece?> {
            return Square.values.associateWith { null } // Mapa imutável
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
            if (square.black) board[square] = Pawn(Player.WHITE)
        }

        for (square in Square.values.take(2 * numPieces)) {
            if (square.black) board[square] = Pawn(Player.BLACK)
        }

        return board
    }

    }
}

fun Board.play(from: Square, to: Square): Map<Square, Piece?> {
    require(this[from] != null) { "No piece to move" }
    require(this[to] == null) { "Destination square is not empty" }
    return this.places.mapValues { (square, piece) ->
        when (square) {
            from -> null // Remove peça da posição atual
            to -> this[from] // Move peça para a nova posição
            else -> piece // Mantém o resto do tabuleiro inalterado
        }
    }
}

operator fun Board.get(square: Square): Piece? = places[square]

