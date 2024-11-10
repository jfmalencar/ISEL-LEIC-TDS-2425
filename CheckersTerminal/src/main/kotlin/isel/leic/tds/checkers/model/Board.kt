package isel.leic.tds.checkers.model

import isel.leic.tds.storage.Serializer
import kotlin.math.absoluteValue

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8
const val BOARD_CELLS = BOARD_DIM * BOARD_DIM   // TODO: Verificar se é necessário

private const val BLACK_LINE_LAST_ROW = 2   // 2 + 1 = 3 <=> 3ª linha
private const val WHITE_LINE_FIRST_ROW = 5  // 5 + 1 = 6 <=> 6ª linha

typealias Places = Map<Square, Piece?>

sealed class Board(val places: Places)
class BoardRun(val turn: Player, places: Places): Board(places)
class BoardWin(val winner: Player, places: Places): Board(places)

// TODO: Corrigir startBoard para utilizar a função abaixo
fun Board(turn: Player = Player.WHITE): Board = BoardRun(turn, startBoard())
// ----------------------------------------------------------------

operator fun Board.get(square: Square) = places[square]

fun startBoard() : Places {
    var places = mapOf<Square, Piece?>()

    val blackPiecesSquares = Square.values.filter { it.row.index <= BLACK_LINE_LAST_ROW && it.black }
    val whitePiecesSquares = Square.values.filter { it.row.index >= WHITE_LINE_FIRST_ROW && it.black }
    val emptySquares = Square.values.filter { !it.black || (it.row.index in (BLACK_LINE_LAST_ROW + 1) until WHITE_LINE_FIRST_ROW) }

    blackPiecesSquares.forEach { places += it to Pawn(Player.BLACK) }
    whitePiecesSquares.forEach { places += it to Pawn(Player.WHITE) }
    emptySquares.forEach { places += it to null }

    return places
}

fun Board.play(from: Square, to: Square): Board {
    require(to.black) { "Invalid destination square" }
    require(this[from] != null) { "No piece to move" }
    require(this[to] == null) { "Destination square is not empty" }
    when (this) {
        is BoardWin -> error("Game Over")
        is BoardRun -> {
            val capturedSquare = getCapturedSquare(from, to)
            val newPlaces = places.mapValues { (square, piece) ->
                when (square) {
                    from -> null // Remove piece from current position
                    to -> this[from] // Move piece to new position
                    capturedSquare -> null // Remove captured piece
                    else -> piece // Keep other pieces unchanged
                }
            }
            return BoardRun(turn.other, newPlaces)
        }
    }
}

fun getCapturedSquare(from: Square, to: Square): Square? {
    val deltaRow = (from.row.index - to.row.index).absoluteValue
    val deltaColumn = (from.column.index - to.column.index).absoluteValue
    if (deltaRow == 2 && deltaColumn == 2) {
        return Square.invoke(Row((from.row.index + to.row.index) / 2), Column((from.column.index + to.column.index) / 2))
    }
    return null
}

object BoardSerializer: Serializer<Board> {
    override fun serialize(data: Board): String {
        val moves = data.places.filterValues { it != null }.map { "${it.key}:${it.value}" }.joinToString(" ")
        return when(data) {
            is BoardRun -> "RUN ${data.turn}"
            is BoardWin -> "WIN ${data.winner}"
        } + " | $moves"
    }

    override fun deserialize(text: String): Board {
        val (state, plays) = text.split(" | ")
        val (type, player) = state.split(" ")
        check(plays.isNotEmpty()) { "Empty board" }
        val placesSaved = plays.split(" ").associate {
            val (square, piece) = it.split(":")
            square.toSquare() to piece.toPiece()
        }
        val places = placesSaved + Square.values.filter { it !in placesSaved }.associateWith { null }
        return when(type) {
            "RUN" -> BoardRun(Player.valueOf(player), places)
            "WIN" -> BoardWin(Player.valueOf(player), places)
            else -> error("Invalid state $type")
        }
    }
}
/*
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



*/

