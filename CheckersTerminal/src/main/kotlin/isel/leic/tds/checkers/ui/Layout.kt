package isel.leic.tds.checkers.ui

import isel.leic.tds.checkers.model.Board.*
import isel.leic.tds.checkers.model.*

fun Board.show() {
    println("   +----------------+")
    for (row in 0 until BOARD_DIM) {
        print(" ${BOARD_DIM - row} |")
        for (column in 0 until BOARD_DIM) {
            val square = Square(Row(row), Column(column))
            if (square.black) {
                val piece = grid[square]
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