package isel.leic.tds.checkers.model


// Caractere inicial da coluna
private const val FIRST_COLUMN_CHAR = 'a'
// Intervalo de índices de colunas válidos
private val VALID_COLUMNS = 0 until BOARD_DIM

@JvmInline
value class Column(val index: Int) {
    // Verifica se o índice da coluna é válido, caso contrário, lança uma exceção IllegalArgumentException
    init {
        require(index in VALID_COLUMNS) { "Invalid column index: $index" }
    }
    // Símbolo da coluna
    val symbol: Char
        get() = FIRST_COLUMN_CHAR + index

    companion object {
        /**
         * Lista privada com todas as colunas válidas
         * Implementada com backing field para não ser recalculada a cada chamada
         */
        private val cache = VALID_COLUMNS.map { Column(it) }
        // Propriedade que devolve a lista de colunas válidas
        val values: List<Column>
            get() = cache
        // Função que devolve a coluna correspondente ao índice
        operator fun invoke(index: Int): Column = cache[index]
    }
}
/**
 * Função de extensão de Char que converte um caracter em uma coluna
 * Se o caracter não for um índice válido, devolve null
 */
fun Char.toColumnOrNull(): Column? {
    val index = this - FIRST_COLUMN_CHAR
    return if (index in VALID_COLUMNS) Column(index) else null
}
