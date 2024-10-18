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
    val curRowIdx = curSquare.row.index
    val curColIdx = curSquare.column.index
    val nextRowIdx = nextSquare.row.index
    val nextColIdx = nextSquare.column.index
    if (nextSquare !in board.grid) return false
    if (!nextSquare.black) return false
    // Verificar se a peça pode mover-se para a frente
    if (nextRowIdx - curRowIdx == 1)
        // Verificar se a peça pode mover-se para a coluna adjacente
        if (nextColIdx - curRowIdx == 1)
            if (nextColIdx - curColIdx == 1 || nextColIdx - curColIdx == -1) return true
    return false
}

