package isel.leic.tds.checkers.ui

import isel.leic.tds.checkers.model.*

fun showBoard(Board: Map<Square, Piece?>) {
    println("   +----------------+")
    for (row in 0 until BOARD_DIM) {
        print(" ${BOARD_DIM - row} |")
        for (column in 0 until BOARD_DIM) {
            val square = Square(Row(row), Column(column))
            if (square.black) {
                val piece = Board[square]
                print(piece?.symbol?.plus(" ") ?: "- ")
            } else print("  ")
        }
        println("|")
    }
    println("   +----------------+")
    print("    ")
    for (column in 0 until BOARD_DIM) {
        print("${Column(column).symbol} ")
    }
    println()
}