package isel.leic.tds.checkers.model

enum class PieceType {
    PAWN, QUEEN,
}
enum class PieceColor {
    WHITE, BLACK,
}

const val WHITE = 'w'
const val BLACK = 'b'

class Piece(val type: PieceType, val color: PieceColor){
    val isKing: Boolean
        get() = type == PieceType.QUEEN
    val symbol:Char
        get() = when (color) {
            PieceColor.WHITE -> if (type == PieceType.PAWN) WHITE else WHITE.uppercaseChar()
            PieceColor.BLACK -> if (type == PieceType.PAWN) BLACK else BLACK.uppercaseChar()
        }
}

fun Piece.canMove(board: Map<Square, Piece?>, curSquare:Square, nextSquare: Square): Boolean {
    val rowDiff = nextSquare.row.index - curSquare.row.index
    if (rowDiff == 1) {
        if (curSquare.column.index == 0) {
            if (nextSquare.column.index == 1) {
                if (board[nextSquare] == null) {
                    return true
                }
            }
        }
        if (curSquare.column.index == 7) {
            if (nextSquare.column.index == 6) {
                if (board[nextSquare] == null) {
                    return true
                }
            }
        }


        val colDiff = nextSquare.column.index - curSquare.column.index
        if (rowDiff == 1) {
            if (colDiff == 1 || colDiff == -1) {
                if (board[nextSquare] == null) {
                    return true
                }
            }
        }
    }
}

