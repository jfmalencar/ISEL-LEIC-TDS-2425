package isel.leic.tds.checkers.model

import isel.leic.tds.checkers.model.Board.BOARD_DIM

@JvmInline
value class Column(val index: Int) {
    init { //Range válido para o index
        require(index in 0 until BOARD_DIM) { "Invalid column index: $index" }
    }

    val symbol: Char //Calcula o símbolo
        get() = 'a' + index

    companion object {
        //Todas as colunas válidas
        val values: List<Column>
            get() = List(BOARD_DIM) { Column(it) }
    }
}
//Cria uma coluna a partir de um simbolo
fun Char.toColumnOrNull(): Column? {
    val index = this - 'a'
    return if (index in 0 until BOARD_DIM) Column(index) else null
}