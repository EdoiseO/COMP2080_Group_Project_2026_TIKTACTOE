public class Main {
    public static void main(String[] args) {
        Board b = new Board();

        System.out.println("--- Initial Board ---");
        b.printBoard();

        // Simulate some moves --testing purposes
        b.makeMove(0, 0, 'X');
        b.makeMove(1, 1, 'X');
        b.makeMove(2, 2, 'X'); // X should win diagonally

        System.out.println("\n--- After Moves ---");
        b.printBoard();

        System.out.println("Winner: " + b.checkWinner()); // Should print 'X'
        System.out.println("Is Full: " + b.isFull());    // Should be false
    }
}