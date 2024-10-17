package isel.leic.tds.checkers.model

enum class PieceType {
    MAN, KING,
}
enum class PieceColor {
    WHITE, BLACK,
}

class Piece(val type: PieceType, val color: PieceColor){

    val isKing: Boolean
        get() = type == PieceType.KING
    val symbol:Char
        get() = when (color) {
            PieceColor.WHITE -> if (type == PieceType.MAN) 'w' else 'W'
            PieceColor.BLACK -> if (type == PieceType.MAN) 'b' else 'B'
        }


    fun promote() = Piece (PieceType.KING, color)
}