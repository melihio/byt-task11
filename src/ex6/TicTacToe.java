package ex6;

public class TicTacToe {
	public static final char EMPTY = '-';
	public static final int NO_MOVE = -1;
	private static final int BOARD_SIZE = 9;
	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
			{ 0, 4, 8 }, { 2, 4, 6 }
	};

	private final String board;

	public TicTacToe(String s) {
		this.board = s;
	}

	public TicTacToe(String s, int position, char player) {
		char[] cells = s.toCharArray();
		cells[position] = player;
		this.board = new String(cells);
	}

	public String getBoard() {
		return board;
	}

	public int suggestMove(char player) {
		int move = findWinningMove(player);
		if (move != NO_MOVE) {
			return move;
		}
		return findFirstEmpty();
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board, i, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			if (isWinningLine(line)) {
				return board.charAt(line[0]);
			}
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstEmpty() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (board.charAt(i) == EMPTY) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private boolean isWinningLine(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first;
	}
}
