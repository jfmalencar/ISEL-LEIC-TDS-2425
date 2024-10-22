package isel.leic.tds.checkers.model

import kotlin.math.abs

enum class PieceType {
    PAWN, QUEEN,
}
enum class PieceColor {
    WHITE, BLACK,
}

const val WHITE = 'w'
const val BLACK = 'b'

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