/**
 * COMP 2080 - Data Structures and Algorithms
 * Project: Tic-Tac-Toe
 * Group 40
 * Authors:
 *    Mohamed Amine OUATAR - 101579629
 *    Kalid Ali  - 101577665
 *    Joshua Zaakir - 101578900
 *    Phillip Onofua - 101489064
 *
 * ================= DESIGN REASONING =================
 *
 * DATA STRUCTURE CHOICE:
 * A fixed-size 2D array (char[][]) is used to represent the 3x3 board.
 ** - Provides O(1) constant-time access and update for any cell using indices.
 * ALGORITHM DESIGN:
 * - Board operations (read/write/check) are optimized for constant-time performance.
 * - This class acts as the "state container" for the game and is used by:
 *      1. Game loop (iterative control)
 *      2. Minimax algorithm (recursive evaluation)
 */

public class Board {
    private char[][] board;
    private static final int SIZE = 3;

    public Board() {
        board = new char[SIZE][SIZE];
        initializeBoard();
    }

    /**
     * Establishes initial state space. O(n^2) where n=3 -> O(1).
     */
    public void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Visualizes the 2D array state for the user.
     */
    public void printBoard() {
        System.out.println();

        // Column header
        System.out.println("     0   1   2");
        System.out.println("   ┌───┬───┬───┐");

        for (int i = 0; i < SIZE; i++) {
            System.out.print(" " + i + " │");

            for (int j = 0; j < SIZE; j++) {
                char cell = (board[i][j] == ' ') ? '.' : board[i][j];
                System.out.print(" " + cell + " │");
            }

            System.out.println();

            if (i < SIZE - 1) {
                System.out.println("   ├───┼───┼───┤");
            }
        }

        System.out.println("   └───┴───┴───┘");
    }

    /**
     * Validation checks for boundaries and occupancy. O(1).
     */
    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE &&
                col >= 0 && col < SIZE &&
                board[row][col] == ' ';
    }

    /**
     * Updates board state. Throws exception for invalid moves.
     */
    public void makeMove(int row, int col, char player) {
        if (!isValidMove(row, col)) {
            throw new IllegalArgumentException("Invalid move!");
        }
        board[row][col] = player;
    }

    /**
     * Reverts a move (Backtracking).
     * - The minimax algorithm explores hypothetical game states.
     * - After exploring a move, it must restore the previous state.
     * - Copying would require O(n^2) time and space per recursive call.
     * - Instead, we modify in-place and undo in O(1).
     */
    public void undoMove(int row, int col) {
        board[row][col] = ' ';
    }

    public char[][] getBoard() {
        return board;
    }

    public int getSize() {
        return SIZE;
    }

    /**
     * Detects terminal state (Draw). O(n^2) -> O(1).
     */
    public boolean isFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }

    /**
     * Determines if a player has won.
     * - Checks all possible winning conditions:
     *      3 rows
     *      3 columns
     *      2 diagonals
     * - Determines leaf node values in the game tree
     */
    public char checkWinner() {
        for (int i = 0; i < SIZE; i++) {
            // Row check
            if (board[i][0] != ' ' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2])
                return board[i][0];

            // Column check
            if (board[0][i] != ' ' &&
                    board[0][i] == board[1][i] &&
                    board[1][i] == board[2][i])
                return board[0][i];
        }

        // Diagonal (top-left → bottom-right)
        if (board[0][0] != ' ' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2])
            return board[0][0];

        // Diagonal (top-right → bottom-left)
        if (board[0][2] != ' ' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0])
            return board[0][2];

        return ' '; // No winner
    }
}
