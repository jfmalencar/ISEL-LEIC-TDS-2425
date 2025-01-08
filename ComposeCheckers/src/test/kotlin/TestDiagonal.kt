import kotlin.test.*
import isel.leic.tds.checkers.model.*

class TestDiagonal {
    @Test
    fun `test diagonal for 4d`() {
        val square = "4d".toSquare()
        val diagonal = Diagonal(square)
        val rightTop = diagonal.rightTop.joinToString { "$it" }
        val leftTop = diagonal.leftTop.joinToString { "$it" }
        val rightBottom = diagonal.rightBottom.joinToString { "$it" }
        val leftBottom = diagonal.leftBottom.joinToString { "$it" }
        assertEquals("5e, 6f, 7g, 8h", rightTop)
        assertEquals("5c, 6b, 7a", leftTop)
        assertEquals("3e, 2f, 1g", rightBottom)
        assertEquals("3c, 2b, 1a", leftBottom)
    }

/*
  - Test diagonal squares for 4d:
    +---+---+---+---+---+---+---+---+
  8 |   |   |   |   |   |   |   | D |
  7 | D |   |   |   |   |   | D |   |
  6 |   | D |   |   |   | D |   |   |
  5 |   |   | D |   | D |   |   |   |
  4 |   |   |   | X |   |   |   |   |
  3 |   |   | D |   | D |   |   |   |
  2 |   | D |   |   |   | D |   |   |
  1 | D |   |   |   |   |   | D |   |
    +---+---+---+---+---+---+---+---+
      a   b   c   d   e   f   g   h
 */

    @Test
    fun `test diagonal size for 4d`() {
        val square = "4d".toSquare()
        val diagonal = Diagonal(square)
        assertEquals(4, diagonal.rightTop.size)
        assertEquals(3, diagonal.leftTop.size)
        assertEquals(3, diagonal.rightBottom.size)
        assertEquals(3, diagonal.leftBottom.size)
    }

    @Test
    fun `test diagonal for 7e`() {
        val square = "7e".toSquare()
        val diagonal = Diagonal(square)
        val rightTop = diagonal.rightTop.joinToString { "$it" }
        val leftTop = diagonal.leftTop.joinToString { "$it" }
        val rightBottom = diagonal.rightBottom[0].toString()
        val leftBottom = diagonal.leftBottom[0].toString()
        assertEquals("8f", rightTop)
        assertEquals("8d", leftTop)
        assertEquals("6f", rightBottom)
        assertEquals("6d", leftBottom)
    }
}