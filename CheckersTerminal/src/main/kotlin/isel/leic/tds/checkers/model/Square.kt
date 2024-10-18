package isel.leic.tds.checkers.model

class Square private constructor(val row: Row, val column: Column) { //A partir de um índice permite Squares únicos

    // Índice da quadrícula
    val index = row.index * BOARD_DIM + column.index
    // Cor da quadrícula (preto ou branco)
    val black = (row.index + column.index) % 2 == 1

    companion object {
        // Lista privada com todas as quadrícul// Lista privada com todas as quadrículas válidas
        private var cache: List<Square> = Row.values.flatMap { row ->
            Column.values.map { col ->
                Square(row, col)
            }
        }

        // Propriedade que devolve a lista de quadrículas válidas
        val values: List<Square>
            get() = cache

        // Função que devolve a quadrícula correspondente ao índice
        operator fun invoke(row: Row, column: Column): Square =
            cache.first { it.row == row && it.column == column } ?: throw IllegalArgumentException("Invalid square")
    }

    // Função que verifica a igualdade entre duas quadrículas
    override fun equals(other: Any?): Boolean {
        if (other !is Square) return false
        return index == other.index
    }

    // Função que devolve a representação textual da quadrícula
    override fun toString(): String = "${row.digit}${column.symbol}"

    // Função que devolve o código de hash da quadrícula
    override fun hashCode(): Int = 31 * row.hashCode() + column.hashCode()
}

/**
 * Função de extensão de String que converte uma string em uma quadrícula
 * Se a string não for uma quadrícula válida, devolve null
 */
fun String.toSquareOrNull(): Square? {
    if (this.length != 2) return null
    val row = this[0].toRowOrNull()
    val col = this[1].toColumnOrNull()
    return if (row != null && col != null) Square(row, col) else null
}

/**
 * Função de extensão de String que converte uma string em uma quadrícula
 * Se a string não for uma quadrícula válida, lança uma exceção IllegalArgumentException
 */
fun String.toSquare(): Square =
    toSquareOrNull() ?: throw IllegalArgumentException("Invalid square string: $this")
