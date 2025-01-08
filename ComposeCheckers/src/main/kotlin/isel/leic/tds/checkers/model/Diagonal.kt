package isel.leic.tds.checkers.model

private val diagonalVector = listOf(
    Pair(1, 1), // rightTop (up and right)
    Pair(1, -1), // leftTop (up and left)
    Pair(-1, 1), // rightBottom (down and right)
    Pair(-1, -1) // leftBottom (down and left)
)

class Diagonal(private val square: Square) {

    val rightTop: List<Square>
    val leftTop: List<Square>
    val rightBottom: List<Square>
    val leftBottom: List<Square>

    init {
        rightTop = calculateDiagonalSquares(square, 2)
        leftTop = calculateDiagonalSquares(square, 3)
        rightBottom = calculateDiagonalSquares(square, 0)
        leftBottom = calculateDiagonalSquares(square, 1)

    }

private fun calculateDiagonalSquares(square: Square, idx: Int): List<Square> {
        val result = mutableListOf<Square>()

        val (rowIncrement, colIncrement) = diagonalVector[idx]

        var currentRow = square.row.index
        var currentCol = square.column.index

        var row = square.row
        var col = square.column
        while (row in Row.values && col in Column.values) {
            currentRow += rowIncrement
            currentCol += colIncrement

            row = Row.values.getOrNull(currentRow) ?: break
            col = Column.values.getOrNull(currentCol) ?: break

            result.add(Square(row, col))
        }

        return result
    }

    fun contains(square: Square): Boolean {
        return square in rightTop || square in leftTop || square in rightBottom || square in leftBottom
    }

    fun getDiagonalSection(destination: Square): List<Square> {
        val result: List<Square>
        when (destination) {
            in rightTop -> {
                val idx = rightTop.indexOf(destination)
                result = rightTop.subList(0, idx)
            }
            in leftTop -> {
                val idx = leftTop.indexOf(destination)
                result = leftTop.subList(0, idx)
            }
            in rightBottom -> {
                val idx = rightBottom.indexOf(destination)
                result = rightBottom.subList(0, idx)
            }
            in leftBottom -> {
                val idx = leftBottom.indexOf(destination)
                result = leftBottom.subList(0, idx)
            }
            else -> throw IllegalArgumentException("Destination square is not in a diagonal")
        }
        return result
    }
}