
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

        // Create Board object
        Board board = new Board();
        Scanner input = new Scanner(System.in);

        // Create Ship objects
        Ship carrier = new Ship("Carrier", 5);
        Ship battleship = new Ship("Battleship", 4);
        Ship cruiser = new Ship("Cruiser", 3);
        Ship submarine = new Ship("Submarine", 3);
        Ship destroyer = new Ship("Destroyer", 2);

        // Display board
        board.displayBoard();

        // Place all five ships
        placeShipWithInput(input, board, carrier);
        placeShipWithInput(input, board, battleship);
        placeShipWithInput(input, board, cruiser);
        placeShipWithInput(input, board, submarine);
        placeShipWithInput(input, board, destroyer);

        System.out.println("All ships have been placed!");
        board.displayBoard();
    }

    // Getting user input and placing ships
    public void placeShipWithInput(Scanner input, Board board, Ship ship) {

        boolean placed = false;

        while (!placed) {

            System.out.println("\nPlace your " + ship.getName()
                    + " (" + ship.getLength() + " holes long)");

            System.out.println("Enter row (1-10):");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }

            int row = input.nextInt();

            System.out.println("Enter column (1-10):");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.next();
            }

            int col = input.nextInt();

            System.out.println("Enter direction (h for horizontal / v for vertical):");
            String direction = input.next().toLowerCase();

            // Convert short direction into full word
            if (direction.equals("h")) {
                direction = "horizontal";
            } else if (direction.equals("v")) {
                direction = "vertical";
            }

            // Attempt to place ship
            placed = board.placeShip(
                    row - 1,
                    col - 1,
                    ship.getLength(),
                    direction
            );

            if (!placed) {
                System.out.println("Please try again!");
            }
        }

        // Display updated board
        board.displayBoard();
    }
}