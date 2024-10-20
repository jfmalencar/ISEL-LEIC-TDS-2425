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
    if (this.isKing){
        if (Math.abs(rowDiff) == Math.abs(colDiff ) && board[nextSquare] == null) {
            return true
        }
    }
    //Se for peão, pode andar uma linha e uma coluna. Verifica se posição destino válida
    if (this.type == PieceType.PAWN) {
        if (this.color == PieceColor.WHITE && rowDiff == 1 && Math.abs(colDiff) == 1 && board[nextSquare] == null) {
            return true
        }
        if (this.color == PieceColor.BLACK && rowDiff == -1 && Math.abs(colDiff) == 1 && board[nextSquare] == null) {
            return true
        }
    }
    //Verifica por capturas: Salta por outras casas
    if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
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

