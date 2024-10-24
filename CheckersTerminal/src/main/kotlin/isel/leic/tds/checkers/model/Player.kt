package isel.leic.tds.checkers.model

enum class Player {
    WHITE, BLACK;
    val other get() = if (this == WHITE) BLACK else WHITE
    val symbol get() = if (this == WHITE) 'w' else 'b'
}