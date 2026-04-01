public class MinimaxAI {
    private char aiSymbol;
    private char humanSymbol;

    public MinimaxAI(char aiSymbol, char humanSymbol) {
        this.aiSymbol = aiSymbol;
        this.humanSymbol = humanSymbol;
    }

    private int minimax(char[][] board, int depth, boolean isMaximizing) {
        //Check if the game is over
        if (isTerminal(board)) {
            return evaluate(board, depth);
        }

        //Max / AI turn
        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    if (board[row][col] == ' ') {
                        board[row][col] = aiSymbol;

                        int score = minimax(board, depth + 1, false);

                        board[row][col] = ' ';

                        if (score > bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }

            return bestScore;
        }

        //Min / Players turn
        else {
            int bestScore = Integer.MAX_VALUE;
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    if (board[row][col] == ' ') {
                        board[row][col] = humanSymbol;
                        int score = minimax(board, depth + 1, true);
                        board[row][col] = ' ';
                        if (score < bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }
            return bestScore;
        }
    }

    private boolean isTerminal(char[][] board) {
        throw new UnsupportedOperationException("TODO: implement terminal-state detection.");
    }

    private int evaluate(char[][] board, int depth) {
        throw new UnsupportedOperationException("TODO: implement board evaluation.");
    }
}
