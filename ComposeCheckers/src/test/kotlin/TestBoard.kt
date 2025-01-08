import isel.leic.tds.checkers.model.*

import kotlin.test.*

class TestBoard {
    private fun consecutivePlays(board: Board, plays: List<Pair<Square, Square>>): Board {
        var newBoard = board
        for (play in plays) {
            newBoard = newBoard.play(play.first, play.second)
        }
        return newBoard
    }

    @Test
    fun `test board play`() {
        val action1 = "3a".toSquare() to "4b".toSquare()
        val action2 = "6b".toSquare() to "5c".toSquare()
        val action3 = "3e".toSquare() to "4d".toSquare()
        val action4 = "6f".toSquare() to "5e".toSquare()

        assertFailsWith<IllegalArgumentException>("There are captures available") { consecutivePlays(Board(), listOf(action1, action2, action3, action4)) }
    }
    @Test
    fun `test invalid black move`() {
        val places = mapOf(
            "7e".toSquare() to Pawn(Player.BLACK)
        )
        val board = BoardRun(Player.BLACK, places)
        assertFailsWith<IllegalArgumentException> { board.play("7e".toSquare(), "8d".toSquare()) }
    }
    @Test
    fun `test invalid white move`() {
        val places = mapOf(
            "7e".toSquare() to Pawn(Player.WHITE)
        )
        val board = BoardRun(Player.WHITE, places)
        assertFailsWith<IllegalArgumentException> { board.play("7e".toSquare(), "6d".toSquare()) }
    }
    @Test
    fun `test promotion`() {
        val places = mapOf(
            "7a".toSquare() to Pawn(Player.WHITE),
            "2b".toSquare() to Pawn(Player.BLACK)
        )

        val board = BoardRun(Player.WHITE, places)

        val action1 = "7a".toSquare() to "8b".toSquare()
        val action2 = "2b".toSquare() to "1a".toSquare()

        val newBoard = consecutivePlays(board, listOf(action1, action2))

        val piece1 = newBoard["8b".toSquare()]
        val piece2 = newBoard["1a".toSquare()]
        assert(piece1 is Queen)
        assert(piece2 is Queen)
    }

    @Test
    fun `test board win`() {
        val places = mapOf(
            "7a".toSquare() to Pawn(Player.WHITE)
        )
        val board = BoardRun(Player.WHITE, places)
        val newBoard = board.play("7a".toSquare(), "8b".toSquare())
        assert(newBoard is BoardWin)
        assertEquals(Player.WHITE, (newBoard as BoardWin).winner)
    }

    @Test
    fun `test white pawn capture`() {
        val places = mapOf(
            "4d".toSquare() to Pawn(Player.WHITE),
            "5e".toSquare() to Pawn(Player.BLACK)
        )
        val board = BoardRun(Player.WHITE, places)
        val newBoard = board.play("4d".toSquare(), "6f".toSquare())
        assert(newBoard["6f".toSquare()] is Pawn)
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test black pawn capture`() {
        val places = mapOf(
            "5e".toSquare() to Pawn(Player.BLACK),
            "4d".toSquare() to Pawn(Player.WHITE)
        )
        val board = BoardRun(Player.BLACK, places)
        val newBoard = board.play("5e".toSquare(), "3c".toSquare())
        assert(newBoard["3c".toSquare()] is Pawn)
        assert(newBoard is BoardWin)
    }

    @Test
    fun `test white queen capture`() {
        val places = mapOf(
            "4d".toSquare() to Queen(Player.WHITE),
            "5e".toSquare() to Pawn(Player.BLACK)
        )
        val board = BoardRun(Player.WHITE, places)
        val newBoard = board.play("4d".toSquare(), "7g".toSquare())
        assert(newBoard["7g".toSquare()] is Queen)
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test black queen capture`() {
        val places = mapOf(
            "4d".toSquare() to Queen(Player.BLACK),
            "5e".toSquare() to Pawn(Player.WHITE)
        )
        val board = BoardRun(Player.BLACK, places)
        val newBoard = board.play("4d".toSquare(), "7g".toSquare())
        assert(newBoard["7g".toSquare()] is Queen)
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test white queen capture multiple`() {
        val places = mapOf(
            "4d".toSquare() to Queen(Player.WHITE),
            "5e".toSquare() to Pawn(Player.BLACK),
            "6f".toSquare() to Queen(Player.BLACK),
            "7g".toSquare() to Pawn(Player.BLACK)
        )
        val board = BoardRun(Player.WHITE, places)
        val newBoard = board.play("4d".toSquare(), "8h".toSquare())
        assert(newBoard["8h".toSquare()] is Queen)
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test black queen capture multiple`() {
        val places = mapOf(
            "4d".toSquare() to Queen(Player.BLACK),
            "5e".toSquare() to Pawn(Player.WHITE),
            "6f".toSquare() to Queen(Player.WHITE),
            "7g".toSquare() to Pawn(Player.WHITE)
        )
        val board = BoardRun(Player.BLACK, places)
        val newBoard = board.play("4d".toSquare(), "8h".toSquare())
        assert(newBoard["8h".toSquare()] is Queen)
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test white win by black pawn unable to move`() {
        val places = mapOf(
            "4d".toSquare() to Pawn(Player.BLACK),
            "3c".toSquare() to Pawn(Player.WHITE),
            "3e".toSquare() to Queen(Player.WHITE),
            "5c".toSquare() to Pawn(Player.WHITE),
            "5e".toSquare() to Pawn(Player.WHITE),
            "2b".toSquare() to Pawn(Player.WHITE),
            "2f".toSquare() to Pawn(Player.WHITE),
            "6f".toSquare() to Pawn(Player.WHITE),

        )
        val board = BoardRun(Player.WHITE, places)
        val newBoard = board.play("6f".toSquare(), "7g".toSquare())
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test black win by white pawn unable to move`() {
        val places = mapOf(
            "4d".toSquare() to Pawn(Player.WHITE),
            "3c".toSquare() to Pawn(Player.BLACK),
            "3e".toSquare() to Pawn(Player.BLACK),
            "5c".toSquare() to Pawn(Player.BLACK),
            "5e".toSquare() to Pawn(Player.BLACK),
            "6b".toSquare() to Pawn(Player.BLACK),
            "6f".toSquare() to Pawn(Player.BLACK),
            "3g".toSquare() to Pawn(Player.BLACK),

        )
        val board = BoardRun(Player.BLACK, places)
        val newBoard = board.play("3g".toSquare(), "2h".toSquare())
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test white win by black queen unable to move`() {
        val places = mapOf(
            "4d".toSquare() to Queen(Player.BLACK),
            "3c".toSquare() to Pawn(Player.WHITE),
            "3e".toSquare() to Pawn(Player.WHITE),
            "5c".toSquare() to Pawn(Player.WHITE),
            "5e".toSquare() to Pawn(Player.WHITE),
            "2b".toSquare() to Pawn(Player.WHITE),
            "2f".toSquare() to Pawn(Player.WHITE),
            "1a".toSquare() to Pawn(Player.WHITE),
            "1g".toSquare() to Pawn(Player.WHITE),
            "6b".toSquare() to Pawn(Player.WHITE),
            "7a".toSquare() to Pawn(Player.WHITE),
            "6f".toSquare() to Pawn(Player.WHITE),
            "7g".toSquare() to Pawn(Player.WHITE),
            "8h".toSquare() to Pawn(Player.WHITE),
            "7e".toSquare() to Pawn(Player.WHITE),
        )
        val board = BoardRun(Player.WHITE, places)
        val newBoard = board.play("7e".toSquare(), "8d".toSquare())
        assert(newBoard is BoardWin)
    }
    @Test
    fun `test black win by white queen unable to move`() {
        val places = mapOf(
            "4d".toSquare() to Queen(Player.WHITE),
            "3c".toSquare() to Pawn(Player.BLACK),
            "3e".toSquare() to Pawn(Player.BLACK),
            "5c".toSquare() to Pawn(Player.BLACK),
            "5e".toSquare() to Pawn(Player.BLACK),
            "2b".toSquare() to Pawn(Player.BLACK),
            "2f".toSquare() to Pawn(Player.BLACK),
            "1a".toSquare() to Pawn(Player.BLACK),
            "1g".toSquare() to Pawn(Player.BLACK),
            "6b".toSquare() to Pawn(Player.BLACK),
            "7a".toSquare() to Pawn(Player.BLACK),
            "6f".toSquare() to Pawn(Player.BLACK),
            "7g".toSquare() to Pawn(Player.BLACK),
            "8h".toSquare() to Pawn(Player.BLACK),
            "7e".toSquare() to Pawn(Player.BLACK),
        )
        val board = BoardRun(Player.BLACK, places)
        val newBoard = board.play("7e".toSquare(), "6d".toSquare())
        assert(newBoard is BoardWin)
    }
}