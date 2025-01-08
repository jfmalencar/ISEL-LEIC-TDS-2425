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
    if (length != 2) return null
    val rowChar = this[0].digitToIntOrNull() ?: return null
    val colChar = this[1].lowercaseChar() // Converte para minúsculo
    val row = Row.values.getOrNull(BOARD_DIM - rowChar) ?: return null // Converte para o número da linha pois o nº das linhas é inverso ao representado graficamente
    val col = Column.values.find { it.symbol == colChar } ?: return null
    return Square(row, col)
}

/**
 * Função de extensão de String que converte uma string em uma quadrícula
 * Se a string não for uma quadrícula válida, lança uma exceção IllegalArgumentException
 */
fun String.toSquare(): Square =
    toSquareOrNull() ?: throw IllegalArgumentException("Invalid square string: $this")


/**
 * Função de extensão de Square que retorna true se a quadrícula é uma quadrícula de promoção
 */
fun Square.isPromotionSquare(player: Player): Boolean =
    (player == Player.WHITE && row.index == 0) || (player == Player.BLACK && row.index == BOARD_DIM - 1)