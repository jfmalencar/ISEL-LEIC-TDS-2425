package isel.leic.tds.checkers.model

import kotlin.math.abs

typealias PieceSymbol = Char

val QUEEN_SYMBOLS = 'A'..'Z'

sealed class Piece {
    abstract val player: Player
    abstract fun canMove(places: Places, from: Square, to: Square): Boolean
    abstract fun canCapture(places: Places, from: Square, to: Square): Boolean
    abstract fun possibleCaptures(places: Places, from: Square): List<Square>
    abstract fun possibleMoves(places: Places, from: Square): List<Square>
    abstract fun hasCaptures(places: Places, from: Square): Boolean
    abstract fun hasMoves(places: Places, from: Square): Boolean

    override fun toString(): String {
        return when (this) {
            is Pawn -> player.symbol
            is Queen -> player.symbol.uppercase()
        }.toString()
    }
}

fun String.toPiece(): Piece? {
    if (this.isBlank()) return null
    val player = Player.entries.first { it.symbol == this[0].lowercaseChar() }
    return when (this[0]) {
        in QUEEN_SYMBOLS -> Queen(player)
        else -> Pawn(player)
    }
}

fun Piece.getCapturedPiecesSquares(from: Square, to: Square): Set<Square> {
    val diagonal = Diagonal(from)
    val result = mutableSetOf<Square>()
    when(to) {
        in diagonal.leftTop -> {
            for (i in diagonal.leftTop) {
                if (i == to) break
                result.add(i)
            }
        }
        in diagonal.rightTop -> {
            for (i in diagonal.rightTop) {
                if (i == to) break
                result.add(i)
            }
        }
        in diagonal.leftBottom -> {
            for (i in diagonal.leftBottom) {
                if (i == to) break
                result.add(i)
            }
        }
        in diagonal.rightBottom -> {
            for (i in diagonal.rightBottom) {
                if (i == to) break
                result.add(i)
            }
        }
        else -> throw IllegalArgumentException("Destination square is not in a diagonal")
    }
    return result
}

fun Piece.promote(to: Square): Piece {
    if (this is Queen) return this
    else if (to.isPromotionSquare(player)) return Queen(player)
    return this
}

class Pawn(override val player: Player) : Piece() {
    override fun canMove(places: Places, from: Square, to: Square): Boolean {
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
        val fowardDiagonal = when (player) {
            Player.WHITE -> diagonal.leftTop + diagonal.rightTop
            Player.BLACK -> diagonal.leftBottom + diagonal.rightBottom
        }
        val diagonalSection = diagonal.getDiagonalSection(to)
        return diagonalSection.isEmpty() && to in fowardDiagonal && to !in places.keys
    }

    override fun canCapture(places: Places, from: Square, to: Square): Boolean {
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
        val diagonalSection = diagonal.getDiagonalSection(to)

        // TODO() - Fix situation where diagonalSection is empty (Throw exception)?
        if (diagonalSection.isEmpty() || diagonalSection.size != 1) {
            return false
        }

        if (diagonalSection.all {places[it]?.player == player.other } && places[to] == null) {
            return true
        }
        return false
    }

    override fun possibleCaptures(places: Places, from: Square): List<Square> {
        val diagonal = Diagonal(from)
        val fowardDiagonalSquares = when (this.player) {
            Player.WHITE ->
                (diagonal.leftTop + diagonal.rightTop)

            Player.BLACK ->
                (diagonal.leftBottom + diagonal.rightBottom)
        }
        return fowardDiagonalSquares.filter { canCapture(places, from, it) }
    }

    override fun hasCaptures(places: Places, from: Square) =
        possibleCaptures(places, from).isNotEmpty()

    override fun possibleMoves(places: Places, from: Square): List<Square> {
        val diagonal = Diagonal(from)
        val fowardDiagonalSquares = when (this.player) {
            Player.WHITE ->
                (diagonal.leftTop + diagonal.rightTop)

            Player.BLACK ->
                (diagonal.leftBottom + diagonal.rightBottom)
        }
        return fowardDiagonalSquares.filter { canMove(places, from, it) }
    }
    override fun hasMoves(places: Places, from: Square): Boolean =
        possibleMoves(places, from).isNotEmpty()
}

class Queen(override val player: Player) : Piece() {
    override fun canMove(places: Places, from: Square, to: Square): Boolean {
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
        val diagonalSection = diagonal.getDiagonalSection(to)

        if (diagonalSection.any() { places[it] != null }) {
            return false
        }
        if (places[to] != null) {
            return false
        }
        return true
    }

    override fun canCapture(places: Places, from: Square, to: Square): Boolean {
        val diagonal = Diagonal(from)
        require(diagonal.contains(to)) { "Destination square is not in a diagonal" }
        val diagonalSection = diagonal.getDiagonalSection(to)

        if (diagonalSection.isEmpty() || diagonalSection.all { places[it] == null }) {
            return false
        }

        if (diagonalSection.any() { places[it]?.player == player } || places[to] != null) {
            return false
        }
        return true
    }

    override fun possibleCaptures(places: Places, from: Square): List<Square> {
        val diagonal = Diagonal(from)
        val allSquaresInDiagonal = (diagonal.leftTop + diagonal.rightTop + diagonal.leftBottom + diagonal.rightBottom)
        return allSquaresInDiagonal.filter { canCapture(places, from, it) }
    }

    override fun hasCaptures(places: Places, from: Square): Boolean =
        possibleCaptures(places, from).isNotEmpty()

    override fun possibleMoves(places: Places, from: Square): List<Square> {
        val diagonal = Diagonal(from)
        val allSquaresInDiagonal = (diagonal.leftTop + diagonal.rightTop + diagonal.leftBottom + diagonal.rightBottom)
        return allSquaresInDiagonal.filter { canMove(places, from, it) }
    }

    override fun hasMoves(places: Places, from: Square): Boolean =
        possibleMoves(places, from).isNotEmpty()
}


fun Piece.possibleTargets(places: Places, from: Square): Set<Square> {
    if (this.player.hasCaptures(places)) {
        return this.possibleCaptures(places, from).toSet()
    } else if (this.player.hasMoves(places)) {
        return this.possibleMoves(places, from).toSet()
    }
    throw IllegalStateException("Player has no moves or captures")
}