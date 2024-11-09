package isel.leic.tds.checkers.model

import kotlin.math.abs

typealias PieceSymbol = Char

val QUEEN_SYMBOLS = 'A'..'Z'

sealed class Piece {
    abstract val player: Player
    abstract fun canMove(board: Board, from: Square, to: Square): Boolean
    abstract fun canCapture(board: Board, from: Square, to: Square): Boolean

    override fun toString(): String {
        return when (this) {
            is Pawn -> player.symbol
            is Queen -> player.symbol.uppercase()
        }.toString()
    }
}

fun String.toPiece(): Piece? {
    if (this.isBlank()) return null
    val player = Player.entries.first { it.symbol == this[0].lowercaseChar() }
    return when (this[0]) {
        in QUEEN_SYMBOLS -> Queen(player)
        else -> Pawn(player)
    }
}


class Pawn(override val player: Player) : Piece() {
    override fun canMove(board: Board, from: Square, to: Square): Boolean {
        val rowDiff = to.row.index - from.row.index
        val colDiff = to.column.index - from.column.index

        if (player == Player.WHITE && rowDiff == -1 && abs(colDiff) == 1 && board[to] == null) {
            return true
        }
        if (player == Player.BLACK && rowDiff == 1 && abs(colDiff) == 1 && board[to] == null) {
            return true
        }
        return false
    }

    override fun canCapture(board: Board, from: Square, to: Square): Boolean {
        val rowDiff = to.row.index - from.row.index
        val colDiff = to.column.index - from.column.index

        if (abs(rowDiff) == 2 && abs(colDiff) == 2) {
            val middleSquare = Square(
                Row((from.row.index + to.row.index) / 2),
                Column((from.column.index + to.column.index) / 2)
            )
            val middlePiece = board[middleSquare]

            if (player == Player.WHITE && middlePiece != null && middlePiece.player == Player.BLACK && board[to] == null) {
                return true
            }
            if (player == Player.BLACK && middlePiece != null && middlePiece.player == Player.WHITE && board[to] == null) {
                return true
            }
        }
        return false
    }
    //TODO Ligar isto ao restante para transformar o simbolo da peça ao ficar queen
    fun hasReachedOppositeSide(board: Board): Queen {
        val square = board.places.filterValues { it == this }.keys.first()
        when (player) {
            Player.WHITE -> square.row.index == 0
            Player.BLACK -> square.row.index == BOARD_DIM-1
        }
        return Queen(player)
    }
}

class Queen(override val player: Player) : Piece() {
    override fun canMove(board: Board, from: Square, to: Square): Boolean {
        val rowDiff = to.row.index - from.row.index
        val colDiff = to.column.index - from.column.index

        if (abs(rowDiff) == abs(colDiff)) {
            val rowStep = if (rowDiff > 0) 1 else -1
            val colStep = if (colDiff > 0) 1 else -1
            var currentRow = from.row.index + rowStep
            var currentCol = from.column.index + colStep

            while (currentRow != to.row.index && currentCol != to.column.index) {
                val currentSquare = Square(Row(currentRow), Column(currentCol))
                if (board[currentSquare] != null) {
                    return false
                }
                currentRow += rowStep
                currentCol += colStep
            }
            return true
        }
        return false
    }


    override fun canCapture(board: Board, from: Square, to: Square): Boolean {
        val rowDiff = to.row.index - from.row.index
        val colDiff = to.column.index - from.column.index

        if (abs(rowDiff) == abs(colDiff)) {
            val rowStep = if (rowDiff > 0) 1 else -1
            val colStep = if (colDiff > 0) 1 else -1
            var currentRow = from.row.index + rowStep
            var currentCol = from.column.index + colStep
            var capturedPiece: Piece? = null

            while (currentRow != to.row.index && currentCol != to.column.index) {
                val currentSquare = Square(Row(currentRow), Column(currentCol))
                val piece = board[currentSquare]
                if (piece != null) {
                    if (capturedPiece != null || piece.player == player) {
                        return false
                    }
                    capturedPiece = piece
                }
                currentRow += rowStep
                currentCol += colStep
            }
            return capturedPiece != null && board[to] == null
        }
        return false
    }
}

/*
class Piece(val type: PieceType, val color: PieceColor){
    val isQueen: Boolean
        get() = type == PieceType.QUEEN
    val symbol:Char
        get() = when (color) {
            PieceColor.WHITE -> if (type == PieceType.PAWN) WHITE else WHITE.uppercaseChar()
            PieceColor.BLACK -> if (type == PieceType.PAWN) BLACK else BLACK.uppercaseChar()
        }
}

/**
 * A função canMove verifica se uma peça pode mover-se para uma dada casa.
 * Caso a peça seja uma dama, movimentos diagonais em qualquer direção são permitidos.
 * Caso a peça seja um peão, movimentos diagonais para a frente são permitidos.
 * Por implementar:
 *      movimentos para trás;
 */
fun Piece.canMove(board: Map<Square, Piece?>, curSquare:Square, nextSquare: Square): Boolean {
    // Calcular a diferença entre linhas
    val rowDiff = nextSquare.row.index - curSquare.row.index
    // Calcular a diferença entre colunas
    val colDiff = nextSquare.column.index - curSquare.column.index

    //Se for rei, pode andar em qualquer direção
    if (this.isQueen){
        if (Math.abs(rowDiff) == abs(colDiff ) && board[nextSquare] == null) {
            return true
        }
    }
    //Se for peão, pode andar uma linha e uma coluna. Verifica se posição destino válida
    else {
        if (this.color == PieceColor.WHITE && rowDiff == 1 && abs(colDiff) == 1 && board[nextSquare] == null) {
            return true
        }
        if (this.color == PieceColor.BLACK && rowDiff == -1 && abs(colDiff) == 1 && board[nextSquare] == null) {
            return true
        }
    }
    return false
}

/**
 * A função canCapture verifica se uma peça pode capturar uma peça adversária.
 * Caso a peça seja uma dama, movimentos diagonais em qualquer direção são permitidos.
 * Caso a peça seja um peão, movimentos diagonais para a frente são permitidos.
 * Por implementar:
 *      capturas para trás;
 */
fun Piece.canCapture(board: Map<Square, Piece?>, curSquare:Square, nextSquare: Square): Boolean {
    // Calcular a diferença entre linhas
    val rowDiff = nextSquare.row.index - curSquare.row.index
    // Calcular a diferença entre colunas
    val colDiff = nextSquare.column.index - curSquare.column.index

    //Verifica por capturas: Salta por outras casas
    if (abs(rowDiff) == 2 && abs(colDiff) == 2) {
        val middleSquare = Square(
            Row((curSquare.row.index + nextSquare.row.index) / 2),
            Column((curSquare.column.index + nextSquare.column.index) / 2)
        )
        val middlePiece = board[middleSquare]

        // Check if the middle square contains an opponent's piece
        if (middlePiece != null && middlePiece.color != this.color && board[nextSquare] == null) {
            return true
        }
    }
    return false
}
*/
