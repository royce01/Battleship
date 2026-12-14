//ASHER ROYCE ANTHONY
import java.util.Random;
import java.util.ArrayList;

public class BattleshipGame {

    public static void main(String[] args) {

        BattleshipGame game = new BattleshipGame();
        game.start();
    }

    public void start() {

        GameDisplay display = new GameDisplay();

        // Play background music
        SoundManager sound = new SoundManager();
        sound.playMusic();

        // Display the home screen and restart the game
        while (true) {

            display.homeScreen();

            boolean startGame = false;

            // Wait for the player to click start
            while (!startGame) {

                if (StdDraw.isMousePressed()) {

                    double x = StdDraw.mouseX();
                    double y = StdDraw.mouseY();

                    // Check if the start button was clicked
                    if (x >= 8 && x <= 16 &&
                        y >= 4.2 && y <= 5.8) {

                        startGame = true;
                    }

                    // Wait for the mouse to be released
                    while (StdDraw.isMousePressed()) {

                        StdDraw.pause(20);
                    }
                }

                StdDraw.pause(20);
            }

            // Start the game
            playGame(display);

            // Wait for the mouse to be released
            while (StdDraw.isMousePressed()) {

                StdDraw.pause(20);
            }

            // Wait for the player to return to the home screen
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

        ComputerPlayer computer = new ComputerPlayer();

        // Place ships on both boards
        placeAllShips(playerBoard);
        placeAllShips(computerBoard);

        int moves = 0;
        int playerSunk = 0;
        int computerSunk = 0;

        boolean gameOver = false;
        boolean mousePressed = false;

        String message = "Your turn! Attack the enemy fleet.";

        // Start the timer
        long startTime = System.currentTimeMillis();

        // Control when the graphics are refreshed
        long lastSeconds = -1;
        boolean redraw = true;

        // Game loop
        while (!gameOver) {

            long seconds =
                (System.currentTimeMillis() - startTime) / 1000;

            // Only update the graphics when necessary
            if (redraw || seconds != lastSeconds) {

                playerSunk = countSunkShips(playerBoard);
                computerSunk = countSunkShips(computerBoard);

                display.drawBoard(playerBoard, computerBoard,
                        moves, seconds, playerSunk,
                        computerSunk, message);

                lastSeconds = seconds;
                redraw = false;
            }

            // Check if the player clicks
            if (StdDraw.isMousePressed() && !mousePressed) {

                mousePressed = true;
                redraw = true;

                double x = StdDraw.mouseX();
                double y = StdDraw.mouseY();

                // Check if the click is inside the enemy board
                if (x >= 13 && x < 23 && y > 1 && y <= 11) {

                    int col = (int) (x - 13);
                    int row = (int) (11 - y);

                    // Check if the square was already attacked
                    if (computerBoard.isAttacked(row, col)) {

                        message = "You already attacked this square!";
                    }

                    // Player attacks the computer
                    else if (computerBoard.attack(row, col)) {

                        moves++;

                        computerSunk = countSunkShips(computerBoard);

                        // Check if the player has won
                        if (computerBoard.allShipsSunk()) {

                            gameOver = true;
                        }

                        else {

                            // Computer's turn
                            message = "Computer is attacking...";

                            display.drawBoard(playerBoard,
                                    computerBoard, moves, seconds,
                                    playerSunk, computerSunk, message);

                            StdDraw.pause(800);

                            // Computer attacks the player
                            computer.attack(playerBoard);

                            playerSunk = countSunkShips(playerBoard);

                            // Check if the computer has won
                            if (playerBoard.allShipsSunk()) {

                                gameOver = true;
                            }

                            else {

                                message = "Your turn! Attack the enemy fleet.";
                            }
                        }
                    }
                }

                else {

                    message = "Click a square on the enemy board!";
                }
            }

            // Allow the next mouse click
            if (!StdDraw.isMousePressed()) {

                mousePressed = false;
            }

            // Check mouse input without constantly redrawing
            StdDraw.pause(20);
        }

        // Calculate the total time
        long totalTime =
            (System.currentTimeMillis() - startTime) / 1000;

        boolean playerWon = computerBoard.allShipsSunk();

        // Display the final board
        display.drawBoard(playerBoard, computerBoard,
                moves, totalTime,
                countSunkShips(playerBoard),
                countSunkShips(computerBoard),
                "Game Over!");

        StdDraw.pause(1500);

        // Display victory or defeat
        display.resultScreen(playerWon, moves, totalTime);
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

        int shipsSunk = 0;

        ArrayList<Ship> countedShips = new ArrayList<Ship>();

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
