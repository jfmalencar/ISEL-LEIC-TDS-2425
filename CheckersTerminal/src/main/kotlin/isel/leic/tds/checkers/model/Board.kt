package isel.leic.tds.checkers.model

import isel.leic.tds.storage.Serializer
import kotlin.math.absoluteValue

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8

private const val BLACK_LINE_LAST_ROW = 2   // 2 + 1 = 3 <=> 3ª linha
private const val WHITE_LINE_FIRST_ROW = 5  // 5 + 1 = 6 <=> 6ª linha

typealias Places = Map<Square, Piece?>

sealed class Board(val places: Places)
class BoardRun(val turn: Player, places: Places): Board(places)
class BoardWin(val winner: Player, places: Places): Board(places)

fun Board(turn: Player = Player.WHITE): Board = BoardRun(turn, startBoard())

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

// TODO(?): Implementar as condições de vitória, ausência de peças e impossibilidade de movimento
// TODO(?): Implementar as capturas múltiplas
fun Board.play(from: Square, to: Square): Board {
    require(to.black) { "Invalid destination square" }
    requireNotNull(this[from]) { "No piece to move" }
    require(this[to] == null) { "Destination square is not empty" }
    when (this) {
        is BoardWin -> error("Game Over")
        is BoardRun -> {
            when {
                this[from]?.canCapture(this, from, to) == true -> {
                    val capturedSquare = getCapturedSquare(from, to)
                    val newPlaces = places.mapValues { (square, piece) ->
                        when (square) {
                            from -> null // Remove piece from current position
                            to -> this[from]?.promoteIfLastRow(this) // Move piece to new position and promote if necessary
                            capturedSquare -> null // Remove captured piece
                            else -> piece // Keep other pieces unchanged
                        }
                    }

                    /**Alterações começam aqui**/
                    val newBoard = BoardRun(turn, newPlaces)
                    val nextCaptures = Square.values.filter { newBoard[to]?.canCapture(newBoard, to, it) == true }
                    return if (nextCaptures.isNotEmpty()) newBoard else newBoard.checkVictoryConditions()
                }
                this[from]?.canMove(this, from, to) == true -> {
                    val newPlaces = places.mapValues { (square, piece) ->
                        when (square) {
                            from -> null // Remove piece from current position
                            to -> this[from] // Move piece to new position
                            else -> piece // Keep other pieces unchanged
                        }
                    }
                    return BoardRun(turn.other, newPlaces).checkVictoryConditions()
                }
                else -> error("Invalid move")
            }
        }
    }
}
//                    return BoardRun(turn.other, newPlaces)
//                }
//                this[from]?.canMove(this, from, to) ?: false -> {
//                    val newPlaces = places.mapValues { (square, piece) ->
//                        when (square) {
//                            from -> null // Remove piece from current position
//                            to -> this[from] // Move piece to new position
//                            else -> piece // Keep other pieces unchanged
//                        }
//                    }
//                    return BoardRun(turn.other, newPlaces)
//                }
//                else -> error("Invalid move")
//            }
//        }
//    }
//}

fun BoardRun.checkVictoryConditions(): Board {
    val opponent = turn.other
    val opponentPieces = places.values.filter { it?.player == opponent }
    if (opponentPieces.isEmpty()) {
        return BoardWin(turn, places)
    }
    val opponentHasMoves = places.any { (square, piece) ->
        piece?.player == opponent && Square.values.any { piece.canMove(this, square, it) || piece.canCapture(this, square, it) }
    }
    return if (opponentHasMoves) this else BoardWin(turn, places)
}


fun getCapturedSquare(from: Square, to: Square): Square? {
    val deltaRow = (from.row.index - to.row.index).absoluteValue
    val deltaColumn = (from.column.index - to.column.index).absoluteValue
    if (deltaRow == 2 && deltaColumn == 2) {
        return Square(Row((from.row.index + to.row.index) / 2), Column((from.column.index + to.column.index) / 2))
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
