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

        // Create the player and computer boards
        Board playerBoard = new Board();
        Board computerBoard = new Board();

        // Create the computer player
        ComputerPlayer computer = new ComputerPlayer();

        // Place ships on both boards
        placeAllShips(playerBoard);
        placeAllShips(computerBoard);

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

            // Draw the computer's board
            display.drawBoard(computerBoard, moves, seconds, shipsSunk);

            // Check if the player clicks
            if (StdDraw.isMousePressed() && !mousePressed) {

                mousePressed = true;

                double x = StdDraw.mouseX();
                double y = StdDraw.mouseY();

                // Check if the click is inside the board
                if (x >= 1 && x < 11 && y > 1 && y <= 11) {

                    int col = (int) (x - 1);
                    int row = (int) (11 - y);

                    // Player attacks the computer
                    if (computerBoard.attack(row, col)) {

                        moves++;

                        // Check if the player has won
                        if (computerBoard.allShipsSunk()) {

                            gameOver = true;
                        }

                        else {

                            // Computer's turn
                            System.out.println("Computer's turn!");

                            StdDraw.pause(500);

                            computer.attack(playerBoard);

                            // Check if the computer has won
                            if (playerBoard.allShipsSunk()) {

                                gameOver = true;
                            }
                        }
                    }
                }
            }

            // Allow the next mouse click
            if (!StdDraw.isMousePressed()) {

                mousePressed = false;
            }

            // Count the computer's sunk ships
            shipsSunk = countSunkShips(computerBoard);

            StdDraw.pause(20);
        }

        // Calculate the total time
        long totalTime =
            (System.currentTimeMillis() - startTime) / 1000;

        // Display the final results
        if (computerBoard.allShipsSunk()) {

            display.victoryScreen(moves, totalTime);
        }

        else {

            System.out.println("The computer has won!");

            StdDraw.clear();
            StdDraw.setPenColor(StdDraw.RED);
            StdDraw.text(6, 9, "DEFEAT!");

            StdDraw.setPenColor(StdDraw.BLACK);
            StdDraw.text(6, 7, "The computer destroyed your fleet!");
            StdDraw.text(6, 5, "Total moves: " + moves);
            StdDraw.text(6, 3, "Click to play again");

            StdDraw.show();
        }
    }

    // Create and place all five ships
    public void placeAllShips(Board board) {

        Ship carrier = new Ship("Carrier", 5);
        Ship battleship = new Ship("Battleship", 4);
        Ship cruiser = new Ship("Cruiser", 3);
        Ship submarine = new Ship("Submarine", 3);
        Ship destroyer = new Ship("Destroyer", 2);

        placeShipRandomly(board, carrier);
        placeShipRandomly(board, battleship);
        placeShipRandomly(board, cruiser);
        placeShipRandomly(board, submarine);
        placeShipRandomly(board, destroyer);
    }

    // Count the number of sunk ships
    public int countSunkShips(Board board) {

        int sunkSquares = 0;

        // Count the squares belonging to sunk ships
        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                if (board.isShipSunk(row, col)) {

                    sunkSquares++;
                }
            }
        }

        // Count individual ships using their starting positions
        int shipsSunk = 0;

        java.util.ArrayList<Ship> countedShips =
            new java.util.ArrayList<Ship>();

        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                Ship ship = board.getShip(row, col);

                if (ship != null && ship.isSunk() &&
                    !countedShips.contains(ship)) {

                    countedShips.add(ship);
                    shipsSunk++;
                }
            }
        }

        return shipsSunk;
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