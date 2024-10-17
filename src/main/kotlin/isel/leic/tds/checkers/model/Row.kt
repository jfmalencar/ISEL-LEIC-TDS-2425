package isel.leic.tds.checkers.model

import isel.leic.tds.checkers.model.Board.BOARD_DIM


@JvmInline
value class Row(val index: Int){
    init { //Range válido para o index
        require(index in 0 until BOARD_DIM) {"Invalid row index: $index"}
    }

    val digit: Char //Calcula o digito
        get() = ('0' + BOARD_DIM - index)

    companion object{
        //linhas válidas
        val values :List<Row>
            get()= List(BOARD_DIM) {Row(it)}
    }
}
//Cria uma linha a partir de um simbolo
fun Char.toRowOrNull(): Row? {
    val index = BOARD_DIM - (this - '1') - 1
    return if (index in 0 until BOARD_DIM) Row(index) else null
}