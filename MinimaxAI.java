/**
 * COMP 2080 - Data Structures and Algorithms
 * Project: Tic-Tac-Toe
 * Group 40
        * Authors:
        *    Mohamed Amine OUATAR - 101579629
        *    Kalid Ali  - 101577665
        *    Joshua Zaakir - 101578900
        *    Phillip Onofua - 101489064

 *     * ================= DESIGN REASONING =================
 *  * This class is responsible for the AI in the game using the Minimax algorithm.
 *  * The idea is to look at all possible moves the AI can make and figure out
 *  * which one leads to the best outcome.
 *  *
 *  * We treat the game like a tree of moves where:
 *  * - Each move leads to a new board state
 *  * - The algorithm explores these states using recursion
 *  *
 *  * The AI tries to maximize the score, while the human is assumed to minimize it.
 *  * By switching between these two roles, the AI can choose the safest and best move.
 *  *
 *  * We also use backtracking:
 *  * - Make a move
 *  * - Evaluate it
 *  * - Undo it
 *  * This avoids creating new boards and saves memory.
 */
public class MinimaxAI {
    private final char aiSymbol;
    private final char humanSymbol;

    public MinimaxAI(char aiSymbol, char humanSymbol) {
        this.aiSymbol = aiSymbol;
        this.humanSymbol = humanSymbol;
    }

    /**
     * This method checks all possible moves and picks the best one.
     * It tries every empty spot, runs minimax on it, and keeps the move
     * with the highest score.
     */
    public int[] findBestMove(Board board) {

        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};

        // Go through every cell (all possible moves)
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.isValidMove(row, col)) {

                    // Make the move (go deeper into the game tree)
                    board.makeMove(row, col, aiSymbol);

                    // Recursively evaluate this move
                    int score = minimax(board, 0, false);

                    // Undo the move (backtracking to previous state)
                    board.undoMove(row, col);

                    // Keep track of the best move
                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = row;
                        bestMove[1] = col;
                    }
                }
            }
        }

        return bestMove;
    }

    /**
     * This is the core recursive function.
     * It explores all possible future moves and assigns a score
     * to each one depending on whether it leads to a win, loss, or draw.
     * isMaximizing:
     * - true → AI's turn (try to get highest score)
     * - false → Human's turn (try to lower the score)
     */
    private int minimax(Board board, int depth, boolean isMaximizing) {

        // Base case: if game is over, return its score
        if (isTerminal(board)) {
            return evaluate(board, depth);
        }
        // AI's turn (maximize score)
        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int row = 0; row < board.getSize(); row++) {
                for (int col = 0; col < board.getSize(); col++) {

                    if (board.isValidMove(row, col)) {

                        board.makeMove(row, col, aiSymbol);

                        // Recursive call (next turn is minimizing player)
                        int score = minimax(board, depth + 1, false);

                        // Undo move (backtracking)
                        board.undoMove(row, col);

                        bestScore = Math.max(bestScore, score);
                    }
                }
            }
            return bestScore;
        } else {
            // Human's turn (minimize score)
            int bestScore = Integer.MAX_VALUE;

            for (int row = 0; row < board.getSize(); row++) {
                for (int col = 0; col < board.getSize(); col++) {
                    if (board.isValidMove(row, col)) {
                        board.makeMove(row, col, humanSymbol);
                        int score = minimax(board, depth + 1, true);
                        board.undoMove(row, col);
                        bestScore = Math.min(bestScore, score);
                    }
                }
            }

            return bestScore;
        }
    }

    /**
     * Checks if the game is over.
     * Either someone won or the board is full (draw).
     */
    private boolean isTerminal(Board board) {
        return board.checkWinner() != ' ' || board.isFull();
    }

    /**
     * Gives a score to the board:
     * +10 → AI wins
     * -10 → Human wins
     *  0  → Draw
     *
     * We subtract/add depth so the AI prefers faster wins
     * and delays losing if possible.
     */
    private int evaluate(Board board, int depth) {
        char winner = board.checkWinner();
        if (winner == aiSymbol) {
            return 10 - depth;
        }
        if (winner == humanSymbol) {
            return depth - 10;
        }
        return 0;
    }
}
