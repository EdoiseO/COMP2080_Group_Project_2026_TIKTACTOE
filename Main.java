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
 * This class basically controls the entire game flow.
 * It connects everything together:
 * - menu selection (1 player or 2 player)
 * - taking user input
 * - switching turns
 * - checking win/draw conditions
 * - running the AI using minimax
 *
 * The actual board is handled in Board.java using a char[][] array
 */
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Welcome to Tic-Tac-Toe! ---");

        int mode = getGameMode();

        if (mode == 1) {
            playOnePlayerGame();
        } else {
            playTwoPlayerGame();
        }

        System.out.println("\nThanks for playing!");
        input.close();
    }

    /**
     * Prompts the user to choose game mode.
     * Keeps asking until a valid option (1 or 2) is entered.
     */
    private static int getGameMode() {
        while (true) {
            System.out.println("\nChoose a game mode:");
            System.out.println("1. One Player (Human vs AI Computer)");
            System.out.println("2. Two Players");
            System.out.print("Enter 1 or 2: ");

            String choice = input.nextLine().trim();

            // will only accept valid inputs
            if (choice.equals("1") || choice.equals("2")) {
                return Integer.parseInt(choice);
            }

            System.out.println("Invalid choice. Please enter 1 or 2.");
        }
    }

    /**
     * Handles the full 2-player game loop.
     * Both players are human and take turns on the same device.
     */
    private static void playTwoPlayerGame() {
        Board board = new Board();

        System.out.println("\n--- Two Player Mode ---");

        System.out.print("Enter name for Player 1: ");
        String player1Name = input.nextLine().trim();

        while (player1Name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter name for Player 1: ");
            player1Name = input.nextLine().trim();
        }

        System.out.print("Enter name for Player 2: ");
        String player2Name = input.nextLine().trim();

        while (player2Name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter name for Player 2: ");
            player2Name = input.nextLine().trim();
        }

        // Player 1 chooses symbol X or 0, Player 2 automatically gets the opposite symbol from what Player 1 chooses
        char player1Symbol = chooseSymbol(player1Name);
        char player2Symbol = (player1Symbol == 'X') ? 'O' : 'X';

        System.out.println(player1Name + " is " + player1Symbol);
        System.out.println(player2Name + " is " + player2Symbol);
        System.out.println("Player X always goes first.");

        char currentSymbol = 'X';

        System.out.println("\nStarting board:");
        board.printBoard();

        // Main game loop
        while (true) {

            // Decide whose turn it is based on symbol
            String currentPlayerName =
                    (currentSymbol == player1Symbol) ? player1Name : player2Name;

            System.out.println("\n" + currentPlayerName + "'s turn (" + currentSymbol + ")");

            // Get a valid move from the player
            int[] move = getHumanMove(board);

            // Apply move to the board
            board.makeMove(move[0], move[1], currentSymbol);
            board.printBoard();

            // Check if someone won
            char winner = board.checkWinner();
            if (winner != ' ') {
                String winnerName =
                        (winner == player1Symbol) ? player1Name : player2Name;

                System.out.println("\n" + winnerName + " wins!");
                break;
            }

            // Check for draw
            if (board.isFull()) {
                System.out.println("\nIt's a draw!");
                break;
            }

            // Switch turns (X ↔ O)
            currentSymbol = (currentSymbol == 'X') ? 'O' : 'X';
        }
    }

    /**
     * Handles the one-player mode against the AI.
     * Uses minimax to determine the best move.
     */
    private static void playOnePlayerGame() {
        Board board = new Board();

        System.out.println("\n--- One Player Mode (vs AI) ---");

        // Get Human player name
        System.out.print("Enter your name: ");
        String humanName = input.nextLine().trim();

        while (humanName.isEmpty()) {
            System.out.print("Name cannot be empty. Enter your name: ");
            humanName = input.nextLine().trim();
        }

        // Human chooses symbol, AI gets the opposite symbol
        char humanSymbol = chooseSymbol(humanName);
        char aiSymbol = (humanSymbol == 'X') ? 'O' : 'X';

        System.out.println(humanName + " is " + humanSymbol);
        System.out.println("Computer is " + aiSymbol);
        System.out.println("Player X always goes first.");

        char currentSymbol = 'X';

        System.out.println("\nStarting board:");
        board.printBoard();

        // Game loop
        while (true) {

            // If it's the human's turn
            if (currentSymbol == humanSymbol) {
                System.out.println("\n" + humanName + "'s turn (" + humanSymbol + ")");

                int[] move = getHumanMove(board);
                board.makeMove(move[0], move[1], humanSymbol);

            } else {
                // AI turn (uses minimax)
                System.out.println("\nComputer's turn (" + aiSymbol + ")...");

                int[] bestMove = findBestMove(board, aiSymbol, humanSymbol);

                board.makeMove(bestMove[0], bestMove[1], aiSymbol);

                System.out.println("Computer played at row " +
                        bestMove[0] + ", column " + bestMove[1]);
            }

            board.printBoard();

            // Check win condition
            char winner = board.checkWinner();
            if (winner != ' ') {
                if (winner == humanSymbol) {
                    System.out.println("\n" + humanName + " wins!");
                } else {
                    System.out.println("\nComputer wins!");
                }
                break;
            }

            // Check draw
            if (board.isFull()) {
                System.out.println("\nIt's a draw!");
                break;
            }

            // Switch turns
            currentSymbol = (currentSymbol == 'X') ? 'O' : 'X';
        }
    }

    /**
     * Lets the player choose X or O.
     * Keeps asking until valid input is entered.
     */
    private static char chooseSymbol(String playerName) {
        while (true) {
            System.out.print(playerName + ", choose your symbol (X/O): ");
            String symbolInput = input.nextLine().trim().toUpperCase();

            if (symbolInput.equals("X") || symbolInput.equals("O")) {
                return symbolInput.charAt(0);
            }

            System.out.println("Invalid symbol. Please enter X or O.");
        }
    }

    /**
     * Gets a valid move (row + column) from the user.
     * Will keep looping until the move is within bounds AND not already taken.
     */
    private static int[] getHumanMove(Board board) {
        while (true) {
            int row = getNumber("Enter row (0-2): ");
            int col = getNumber("Enter column (0-2): ");

            // Validate move using Board class
            if (!board.isValidMove(row, col)) {
                System.out.println("That move is not allowed. Make sure it is in range and the spot is empty.");
                continue;
            }

            return new int[]{row, col};
        }
    }

    /**
     * Safely reads an integer from user input.
     * Prevents crashing if user types something like "abc".
     */
    private static int getNumber(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();

            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Finds the best move for the AI using minimax.
     * It tries every possible move and picks the one with the highest score.
     */
    private static int[] findBestMove(Board board, char aiSymbol, char humanSymbol) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[]{-1, -1};

        char[][] currentBoard = board.getBoard();

        // Try every empty cell
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (currentBoard[row][col] == ' ') {

                    // Try the move
                    board.makeMove(row, col, aiSymbol);

                    // Evaluate it using minimax
                    int score = minimax(board, 0, false, aiSymbol, humanSymbol);

                    // Undo move
                    board.undoMove(row, col);

                    // Keep track of best score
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
     * Core minimax algorithm (recursive).
     *
     * - AI tries to maximize score
     * - Human tries to minimize score
     *
     * depth is used to slightly prioritize faster wins / slower losses
     */
    private static int minimax(Board board, int depth, boolean isMaximizing, char aiSymbol, char humanSymbol) {

        // Check terminal states (win/loss/draw)
        char winner = board.checkWinner();

        if (winner == aiSymbol) {
            return 10 - depth;
        }

        if (winner == humanSymbol) {
            return depth - 10;
        }

        if (board.isFull()) {
            return 0; // draw
        }

        char[][] currentBoard = board.getBoard();

        // AI's turn (maximize score)
        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;

            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {

                    if (currentBoard[row][col] == ' ') {
                        board.makeMove(row, col, aiSymbol);

                        int score = minimax(board, depth + 1, false, aiSymbol, humanSymbol);

                        board.undoMove(row, col);

                        if (score > bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }

            return bestScore;

        } else {
            // Human's turn (minimize score)
            int bestScore = Integer.MAX_VALUE;

            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {

                    if (currentBoard[row][col] == ' ') {
                        board.makeMove(row, col, humanSymbol);

                        int score = minimax(board, depth + 1, true, aiSymbol, humanSymbol);

                        board.undoMove(row, col);

                        if (score < bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }

            return bestScore;
        }
    }
}