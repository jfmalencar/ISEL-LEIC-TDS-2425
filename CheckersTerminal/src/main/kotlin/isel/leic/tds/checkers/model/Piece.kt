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
 *      divisão de movimentos por tipo de peça;
 *      generalização para diferentes tamanhos de tabuleiro.
 */
fun Piece.canMove(board: Map<Square, Piece?>, curSquare:Square, nextSquare: Square): Boolean {
    // Se uma peça for um peão, calcular a diferença entre linhas
    val rowDiff = nextSquare.row.index - curSquare.row.index
    // Se a diferença entre linhas for 1, a peça pode mover-se para a frente
    if (rowDiff == 1) {
        // Caso 1: O índice da coluna da casa atual é 0 (Movimento para a direita apenas)
        if (curSquare.column.index == 0) {
            if (nextSquare.column.index == 1) {
                if (board[nextSquare] == null) {
                    return true
                }
            }
        }
        // Caso 2: O índice da coluna da casa atual é 7 (Movimento para a esquerda apenas)
        if (curSquare.column.index == 7) {
            if (nextSquare.column.index == 6) {
                if (board[nextSquare] == null) {
                    return true
                }
            }
        }
        // Caso 3: O índice da coluna da casa atual é 1 a 6 (Movimento para a direita ou esquerda)
        val colDiff = nextSquare.column.index - curSquare.column.index
        if (rowDiff == 1) {
            if (colDiff == 1 || colDiff == -1) {
                if (board[nextSquare] == null) {
                    return true
                }
            }
        }
    }
    return false
}

