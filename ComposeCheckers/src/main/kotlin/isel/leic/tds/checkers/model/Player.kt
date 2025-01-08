package isel.leic.tds.checkers.model

enum class Player {
    WHITE, BLACK;
    val other get() = if (this == WHITE) BLACK else WHITE
    val symbol get() = if (this == WHITE) 'w' else 'b'
}

fun Player.hasCaptures(places: Places): Boolean {
    val playerPieces = places.filter { it.value.player == this }
    return playerPieces.any { it.value.hasCaptures(places, it.key) }
}

fun Player.hasMoves(places: Places): Boolean {
    val playerPieces = places.filter { it.value.player == this }
    return playerPieces.any { it.value.hasMoves(places, it.key) }
}