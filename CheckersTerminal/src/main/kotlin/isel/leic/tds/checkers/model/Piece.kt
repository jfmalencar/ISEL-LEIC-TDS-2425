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

fun Piece.canMove(board: Board, curSquare:Square, nextSquare: Square): Boolean {
    val curIdx =
}

