package isel.leic.tds.checkers.model

import isel.leic.tds.storage.Serializer

// Constante que representa a dimensão do tabuleiro
const val BOARD_DIM = 8

typealias Places = Map<Square, Piece>

sealed class Board(val places: Places)
class BoardRun(val turn: Player, places: Places): Board(places)
class BoardWin(val winner: Player, places: Places): Board(places)

fun Board(turn: Player = Player.WHITE): Board = BoardRun(turn, startBoard())

operator fun Board.get(square: Square) = places[square]

fun startBoard() : Places {
    var places = mapOf<Square, Piece>()

    val blackPiecesSquares = Square.values.filter { it.row.index <= getFirstBlackLine() && it.black }
    val whitePiecesSquares = Square.values.filter { it.row.index >= getLastWhiteLine() && it.black }

    blackPiecesSquares.forEach { places += it to Pawn(Player.BLACK) }
    whitePiecesSquares.forEach { places += it to Pawn(Player.WHITE) }

    return places
}

private fun getFirstBlackLine(): Int = when(BOARD_DIM) {
    4 -> 0      // 4 -> 0 + 1 = 1ª linha
    6 -> 1      // 8 -> 1 + 1 = 2ª linha
    8 -> 2     // 10 -> 2 + 1 = 3ª linha
    else -> 2
}

private fun getLastWhiteLine(): Int = when(BOARD_DIM) {
    4 -> 3      // 4 -> 3 + 1 = 4ª linha
    6 -> 4      // 8 -> 4 + 1 = 5ª linha
    8 -> 5     // 10 -> 5 + 1 = 6ª linha
    else -> 5
}

fun Board.play(from: Square, to: Square): Board {
    require(from in this.places.keys && from.black) { "Invalid square $from" }
    require(to !in this.places.keys && to.black) { "Invalid square $to" }
    when (this) {
        is BoardWin -> error("Game Over")
        is BoardRun -> {
            val piece = places[from]
            requireNotNull(piece) { "No piece in square $from" }
            if (piece.player.hasCaptures(places)) {
                return if (!piece.canCapture(places, from, to)) throw IllegalArgumentException("There are captures available")
                else {
                    val captured = piece.getCapturedPiecesSquares(from, to)
                    val newPlaces = places - from - captured + (to to piece.promote(to))
                    if (gameWon(turn, newPlaces)) return BoardWin(turn, newPlaces)
                    if (piece.hasCaptures(newPlaces, to)) {
                        BoardRun(turn, newPlaces)
                    } else {
                        BoardRun(turn.other, newPlaces)
                    }
                }
            }
            else {
                if (!piece.canMove(places, from, to)) throw IllegalArgumentException("Invalid move")
                val newPlaces = places - from + (to to piece.promote(to))
                if (gameWon(turn, newPlaces)) return BoardWin(turn, newPlaces)
                return BoardRun(turn.other, newPlaces)
            }
        }
    }
}

private fun gameWon(turn: Player, places: Places): Boolean {
    val otherPlayer = turn.other
    val otherMoves = otherPlayer.hasMoves(places)
    val otherCaptures = otherPlayer.hasCaptures(places)
    val otherPieces = places.values.filter { it.player == otherPlayer }
    return (!otherMoves && !otherCaptures) || otherPieces.isEmpty()
}

object BoardSerializer: Serializer<Board> {
    override fun serialize(data: Board): String {
        val moves = data.places.map { "${it.key}:${it.value}" }.joinToString(" ")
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
            square.toSquare() to (piece.toPiece() ?: error("Invalid piece"))
        }
        return when(type) {
            "RUN" -> BoardRun(Player.valueOf(player), placesSaved)
            "WIN" -> BoardWin(Player.valueOf(player), placesSaved)
            else -> error("Invalid state $type")
        }
    }
}
