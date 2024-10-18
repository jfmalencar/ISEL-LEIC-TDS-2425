package isel.leic.tds.checkers.model

// Dígito inicial da linha
private const val FIRST_ROW_DIGIT = '0' + BOARD_DIM
// Dimensão do tabuleiro
val VALID_ROWS = 0 until BOARD_DIM

@JvmInline
value class Row(val index: Int){
    // Verifica se o índice da linha é válido, caso contrário, lança uma exceção IllegalArgumentException
    init {
        require(index in VALID_ROWS) {"Invalid row index: $index"}
    }

    // Dígito da linha
    val digit: Char //Calcula o digito
        get() = (FIRST_ROW_DIGIT - index)

    companion object{
        /**
         * Lista privada com todas as linhas válidas
         * Implementada com backing field para não ser recalculada a cada chamada
         */
        private val cache = VALID_ROWS.map { Row(it) }

        // Propriedade que devolve a lista de linhas válidas
        val values: List<Row>
            get() = cache

        // Função que devolve a linha correspondente ao índice
        operator fun invoke(index: Int): Row = cache[index]
    }
}

/**
 * Função de extensão de Char que converte um caracter em uma linha
 * Se o caracter não for um índice válido, devolve null
 */
fun Char.toRowOrNull(): Row? {
    val c_index = FIRST_ROW_DIGIT - this
    return if (c_index in VALID_ROWS) Row(c_index) else null
}
