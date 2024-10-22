package isel.leic.tds.checkers.ui

import isel.leic.tds.checkers.model.*

fun showBoard(board: Map<Square, Piece?>, size: Int) {
    // Tamanho dinâmico da borda horizontal
    val boardBorderHoriz = "+${"-".repeat(size * 2)}+"

    println("   $boardBorderHoriz")
    for (row in 0 until size) {
        print(" ${size - row} |") //Nº da linha e adiciona Uma | por linha
        for (column in 0 until size) { //Preenche os quadrados
            val square = Square(Row(row), Column(column))
            if (square.black) {
                val piece = board[square]
                print(piece?.symbol?.plus(" ") ?: "- ") //Se não tiver símbolo, coloca -
            } else {
                print("  ") // Espaços brancos para quadrados brancos
            }
        }
        println("|") // | ao fim da linha
    }
    println("   $boardBorderHoriz")

    // Letras das colunas
    print("    ")
    for (column in 0 until size) {
        print("${Column(column).symbol} ")
    }
    println()
}