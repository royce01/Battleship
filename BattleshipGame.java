
import java.util.Scanner;
import java.util.Random;

public class BattleshipGame {

    public static void main(String[] args) {
        BattleshipGame game = new BattleshipGame();
        game.start();
    }

    public void start() {

        System.out.println("------------------------");
        System.out.println("WELCOME TO BATTLESHIP!!!");
        System.out.println("------------------------");

        // Create Board object
        Board board = new Board();
        Scanner input = new Scanner(System.in);

        // Create Ship objects
        Ship carrier = new Ship("Carrier", 5);
        Ship battleship = new Ship("Battleship", 4);
        Ship cruiser = new Ship("Cruiser", 3);
        Ship submarine = new Ship("Submarine", 3);
        Ship destroyer = new Ship("Destroyer", 2);

        // Randomly place all five ships
        placeShipRandomly(board, carrier);
        placeShipRandomly(board, battleship);
        placeShipRandomly(board, cruiser);
        placeShipRandomly(board, submarine);
        placeShipRandomly(board, destroyer);

        System.out.println("All ships have been placed!");

        board.displayBoard();

        // Count the number of moves
        int moves = 0;

        boolean gameOver = false;

        // Start the timer
        long startTime = System.currentTimeMillis();

        // Allow the player to attack
        while (!gameOver) {

            System.out.println("Enter row (1-10):");

            while (!input.hasNextInt()) {
                System.out.println("Please enter a number!");
                input.next();
            }

            int row = input.nextInt();

            System.out.println("Enter column (1-10):");

            while (!input.hasNextInt()) {
                System.out.println("Please enter a number!");
                input.next();
            }

            int col = input.nextInt();

            // Attack and count valid moves
            if (board.attack(row - 1, col - 1)) {
                moves++;
            }

            // Display the updated board
            board.displayBoard();

            System.out.println("Total moves: " + moves);

            // Check the time taken
            long currentTime = System.currentTimeMillis();
            long seconds = (currentTime - startTime) / 1000;

            System.out.println("Time: " + seconds + " seconds");

            // Check if all five ships have sunk
            if (carrier.isSunk() &&
                battleship.isSunk() &&
                cruiser.isSunk() &&
                submarine.isSunk() &&
                destroyer.isSunk()) {

                gameOver = true;
            }
        }

        // Stop the timer
        long endTime = System.currentTimeMillis();

        // Calculate total time
        long totalTime = (endTime - startTime) / 1000;

        long minutes = totalTime / 60;
        long seconds = totalTime % 60;

        // Calculate accuracy
        double accuracy = (17.0 / moves) * 100;

        // Display final results
        System.out.println("------------------------");
        System.out.println("CONGRATULATIONS!");
        System.out.println("All ships have been sunk!");
        System.out.println("Total moves: " + moves);
        System.out.println("Total time: " + minutes
                + " minutes " + seconds + " seconds");

        System.out.printf("Accuracy: %.2f%%\n", accuracy);

        System.out.println("------------------------");
    }

    // Randomly placing ships
    public void placeShipRandomly(Board board, Ship ship) {

        Random random = new Random();

        boolean placed = false;

        while (!placed) {

            int row = random.nextInt(10);
            int col = random.nextInt(10);

            String direction;

            if (random.nextInt(2) == 0) {
                direction = "horizontal";
            }

            else {
                direction = "vertical";
            }

            placed = board.placeShip(row, col, ship, direction);
        }
    }
}
