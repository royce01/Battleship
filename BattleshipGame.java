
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
