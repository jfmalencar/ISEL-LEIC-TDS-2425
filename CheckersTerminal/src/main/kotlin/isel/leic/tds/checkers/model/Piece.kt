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

    fun promoteIfLastRow(board: Board): Piece {
        return when (this) {
            is Pawn -> if (hasReachedOppositeSide(board)) Queen(player) else this
            else -> this
        }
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
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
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
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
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

    fun hasReachedOppositeSide(board: Board): Boolean {
        val square = board.places.filterValues { it == this }.keys.first()
        return when (player) {
            Player.WHITE -> square.row.index == 0
            Player.BLACK -> square.row.index == BOARD_DIM-1
        }
    }


}

class Queen(override val player: Player) : Piece() {
    override fun canMove(board: Board, from: Square, to: Square): Boolean {
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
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
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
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
