package isel.leic.tds.checkers.model

import isel.leic.tds.checkers.model.Board.BOARD_DIM

class Square private constructor(val index : Int){ //A partir de um índice permite Squares únicos

    val row :Row
        get() = Row((index - column.index)/ BOARD_DIM)
    val column: Column
        get() = Column(index % BOARD_DIM)
    val black:Boolean
        get() = (row.index + column.index) %2 ==1 //Casa preta

    //Cria uma String a partir do seu tipo Square
    override fun toString():String = "${row.digit}${column.symbol}"

    companion object{
        //Todos os valores válidos de Square
        val values: List<Square> = List(BOARD_DIM * BOARD_DIM) { idx: Int -> Square(idx) }
    }

    override fun hashCode(): Int = 31*row.hashCode() + column.hashCode()

    //Se duas ubstancias são iguais graficamente
    override fun equals(other: Any?): Boolean {
        if (other !is Square) return false
        return index == other.index
    }
}


//Verifica se é possivel converter a string para Square
fun String.toSquare(): Square {
    return toSquareOrNull()?: throw IllegalArgumentException("Invalid square string: $this")
}

//Cria um Square a partir da sua representação em String
fun String.toSquareOrNull(): Square? {
    if (length !== 2) return null
    val row = this[0].toRowOrNull()?: return null
    val column = this[1].toColumnOrNull()?: return null
    return Square(row, column)
}
// Retorna Square a partir da lista de Squares possíveis a partir do seu Row e Column
fun Square (row: Row, column: Column): Square =
    Square.values[row.index * BOARD_DIM + column.index % BOARD_DIM]