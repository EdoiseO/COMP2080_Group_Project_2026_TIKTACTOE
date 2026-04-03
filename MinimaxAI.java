public class MinimaxAI {
    private final char aiSymbol;
    private final char humanSymbol;

    public MinimaxAI(char aiSymbol, char humanSymbol) {
        this.aiSymbol = aiSymbol;
        this.humanSymbol = humanSymbol;
    }

    public int[] findBestMove(Board board) {
        if (isTerminal(board)) {
            return new int[]{-1, -1};
        }

        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.isValidMove(row, col)) {
                    board.makeMove(row, col, aiSymbol);
                    int score = minimax(board, 0, false);
                    board.undoMove(row, col);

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

    private int minimax(Board board, int depth, boolean isMaximizing) {
        //Check state of board
        if (isTerminal(board)) {
            return evaluate(board, depth);
        }
        //AI turm (maximizing)
        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int row = 0; row < board.getSize(); row++) {
                for (int col = 0; col < board.getSize(); col++) {
                    if (board.isValidMove(row, col)) {
                        board.makeMove(row, col, aiSymbol);
                        int score = minimax(board, depth + 1, false);
                        board.undoMove(row, col);
                        bestScore = Math.max(bestScore, score);
                    }
                }
            }
            return bestScore;
        //player turn (minimizing)
        } else {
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

    private boolean isTerminal(Board board) {
        return board.checkWinner() != ' ' || board.isFull();
    }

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
