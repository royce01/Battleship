
import java.util.Scanner;

public class BattleshipGame {

    public static void main(String[] args) {
        BattleshipGame game = new BattleshipGame();
        game.start();
    }

    public void start() {

        System.out.println("------------------------");
        System.out.println("WELCOME TO BATTLESHIP!!!");
        System.out.println("------------------------");

        Board board = new Board();
        Scanner input = new Scanner(System.in);

        board.displayBoard();

        // Carrier - 5 holes
        placeShipWithInput(input, board, "Carrier", 5);

        // Battleship - 4 holes
        placeShipWithInput(input, board, "Battleship", 4);

        // Cruiser - 3 holes
        placeShipWithInput(input, board, "Cruiser", 3);

        // Submarine - 3 holes
        placeShipWithInput(input, board, "Submarine", 3);

        // Destroyer - 2 holes
        placeShipWithInput(input, board, "Destroyer", 2);

        System.out.println("All ships have been placed!");
        board.displayBoard();
    }

    // Getting user input and placing ships
    public void placeShipWithInput(Scanner input, Board board, String shipName, int length) {

        boolean placed = false;

        while (!placed) {

            System.out.println("\nPlace your " + shipName + " (" + length + " holes long)");

            System.out.println("Enter row (1-10):");
            int row = input.nextInt();

            System.out.println("Enter column (1-10):");
            int col = input.nextInt();

            System.out.println("Enter direction (horizontal/vertical):");
            String direction = input.next();

            placed = board.placeShip(row - 1, col - 1, length, direction);

            if (!placed) {
                System.out.println("Please try again!");
            }
        }

        board.displayBoard();
    }
}
