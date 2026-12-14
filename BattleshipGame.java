
import java.util.Random;

public class BattleshipGame {

    public static void main(String[] args) {

        BattleshipGame game = new BattleshipGame();
        game.start();
    }

    public void start() {

        GameDisplay display = new GameDisplay();

        // Restart the game
        while (true) {

            playGame(display);

            // Wait for the mouse to be released
            while (StdDraw.isMousePressed()) {
                StdDraw.pause(20);
            }

            // Wait for the player to restart
            while (!StdDraw.isMousePressed()) {
                StdDraw.pause(20);
            }

            while (StdDraw.isMousePressed()) {
                StdDraw.pause(20);
            }
        }
    }

    public void playGame(GameDisplay display) {

        // Create Board object
        Board board = new Board();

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

        int moves = 0;
        int shipsSunk = 0;

        boolean gameOver = false;
        boolean mousePressed = false;

        // Start the timer
        long startTime = System.currentTimeMillis();

        // Game loop
        while (!gameOver) {

            long seconds =
                (System.currentTimeMillis() - startTime) / 1000;

            // Draw the game
            display.drawBoard(board, moves, seconds, shipsSunk);

            // Check if the player clicks
            if (StdDraw.isMousePressed() && !mousePressed) {

                mousePressed = true;

                double x = StdDraw.mouseX();
                double y = StdDraw.mouseY();

                // Check if the click is inside the board
                if (x >= 1 && x < 11 && y > 1 && y <= 11) {

                    int col = (int) (x - 1);
                    int row = (int) (11 - y);

                    // Attack the selected square
                    if (board.attack(row, col)) {
                        moves++;
                    }
                }
            }

            // Allow the next mouse click
            if (!StdDraw.isMousePressed()) {
                mousePressed = false;
            }

            // Count the number of sunk ships
            shipsSunk = 0;

            if (carrier.isSunk()) {
                shipsSunk++;
            }

            if (battleship.isSunk()) {
                shipsSunk++;
            }

            if (cruiser.isSunk()) {
                shipsSunk++;
            }

            if (submarine.isSunk()) {
                shipsSunk++;
            }

            if (destroyer.isSunk()) {
                shipsSunk++;
            }

            // Check if the player has won
            if (shipsSunk == 5) {
                gameOver = true;
            }

            StdDraw.pause(20);
        }

        // Calculate the total time
        long totalTime =
            (System.currentTimeMillis() - startTime) / 1000;

        // Display the final results
        display.victoryScreen(moves, totalTime);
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
