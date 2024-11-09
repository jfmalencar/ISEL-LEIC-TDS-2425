package isel.leic.tds.checkers.ui

import isel.leic.tds.checkers.model.*

fun Clash.show() {
    val clash = this as? ClashRun ?: return
    println("Clash: ${clash.name} you are ${clash.sidePlayer}")
    clash.game.show(sidePlayer)
}

fun Game.show(sidePlayer: Player) = board?.show(sidePlayer)

fun Game.showScore() {
    (Player.entries+null).forEach { player ->
        println("${player?:"Draw"} = ${score[player]}")
    }
}

fun Board.show(sidePlayer: Player) {
    checkNotNull(this) { "No board to show" }

    // Tamanho dinâmico da borda horizontal
    val boardBorderHoriz = "+${"-".repeat(BOARD_DIM * 2)}+"

    print("   $boardBorderHoriz ")
    for (row in 0 until BOARD_DIM) {
        when (row) {
            0 -> println(when (this) {
                is BoardRun -> "Turn: ${this.turn.symbol}"
                is BoardWin -> "Winner: ${this.winner.symbol}"
            })
            1 -> println(when (this) {
                is BoardRun -> "Player: ${sidePlayer.symbol}"
                is BoardWin -> "Player: ${sidePlayer.symbol}"
            })
        }
        print(" ${BOARD_DIM - row} |") //Nº da linha e adiciona Uma | por linha
        for (column in 0 until BOARD_DIM) { //Preenche os quadrados
            val square = Square(Row(row), Column(column))
            if (square.black) {
                val piece = this[square]
                print(piece?.player?.symbol?.plus(" ") ?: "- ") //Se não tiver símbolo, coloca -
            } else {
                print("  ") // Espaços brancos para quadrados brancos
            }
        }
        if (row == 0) {
            print("| ")
        }
        if (row in 1..< BOARD_DIM) {
            println("|") // | ao fim da linha
        }
    }
    println("   $boardBorderHoriz")

    // Letras das colunas
    print("    ")
    for (column in 0 until BOARD_DIM) {
        print("${Column(column).symbol} ")
    }
    println()

}


/*
fun showBoard(`this`: Board?) {
    checkNotNull(`this`) { "No board to show" }

    // Tamanho dinâmico da borda horizontal
    val boardBorderHoriz = "+${"-".repeat(BOARD_DIM * 2)}+"

    println("   $boardBorderHoriz")
    for (row in 0 until BOARD_DIM) {
        print(" ${BOARD_DIM - row} |") //Nº da linha e adiciona Uma | por linha
        for (column in 0 until BOARD_DIM) { //Preenche os quadrados
            val square = Square(Row(row), Column(column))
            if (square.black) {
                val piece = `this`[square]
                print(piece?.player?.symbol?.plus(" ") ?: "- ") //Se não tiver símbolo, coloca -
            } else {
                print("  ") // Espaços brancos para quadrados brancos
            }
        }
        println("|") // | ao fim da linha
    }
    println("   $boardBorderHoriz")

    // Letras das colunas
    print("    ")
    for (column in 0 until BOARD_DIM) {
        print("${Column(column).symbol} ")
    }
    println()
    println(when (`this`) {
        is BoardRun -> "Turn: ${`this`.turn.symbol}"
        is BoardWin -> "Winner: ${`this`.winner.symbol}"
    })
}

 */