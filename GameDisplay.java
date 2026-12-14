//ASHER ROYCE ANTHONY
import java.awt.Color;
import java.awt.Font;

public class GameDisplay {

    public GameDisplay() {

        StdDraw.setCanvasSize(1200, 700);
        StdDraw.setXscale(0, 24);
        StdDraw.setYscale(0, 14);
        StdDraw.setTitle("Battleship - Player vs CPU");
        StdDraw.enableDoubleBuffering();
    }

    // Display the home screen
    public void homeScreen() {

        StdDraw.clear(new Color(10, 25, 41));

        StdDraw.setPenColor(Color.WHITE);

        StdDraw.setFont(new Font("Arial", Font.PLAIN, 30));
        StdDraw.text(12, 11, "WELCOME TO");

        StdDraw.setFont(new Font("Arial", Font.BOLD, 65));
        StdDraw.text(12, 9.5, "BATTLESHIP");

        StdDraw.setFont(new Font("Arial", Font.PLAIN, 20));
        StdDraw.text(12, 8,
                "Command your fleet. Destroy the enemy.");

        // Draw the start button
        StdDraw.setPenColor(new Color(25, 67, 94));
        StdDraw.filledRectangle(12, 5, 4, 0.8);

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.rectangle(12, 5, 4, 0.8);

        StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
        StdDraw.text(12, 5, "START GAME");

        StdDraw.setFont(new Font("Arial", Font.PLAIN, 16));
        StdDraw.text(12, 1, "PLAYER VS CPU");

        StdDraw.show();
    }

    // Display both boards
    public void drawBoard(Board playerBoard, Board computerBoard,
                          int moves, long seconds, int playerSunk,
                          int computerSunk, String message) {

        StdDraw.clear(new Color(10, 25, 41));

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 32));

        StdDraw.text(12, 13.4, "BATTLESHIP");

        StdDraw.setFont(new Font("Arial", Font.BOLD, 18));

        // Display moves and time
        StdDraw.text(4, 12.5, "Moves: " + moves);

        StdDraw.text(12, 12.5, "Time: " +
                String.format("%02d:%02d",
                seconds / 60, seconds % 60));

        // Board titles
        StdDraw.text(6, 11.8, "YOUR FLEET");
        StdDraw.text(18, 11.8, "ENEMY FLEET");

        // Draw player and computer grids
        drawGrid(playerBoard, 1, true);
        drawGrid(computerBoard, 13, false);

        // Display remaining ships
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 16));

        StdDraw.text(6, 0.7,
                "Ships remaining: " + (5 - playerSunk));

        StdDraw.text(18, 0.7,
                "Ships remaining: " + (5 - computerSunk));

        // Display game message
        StdDraw.setPenColor(Color.YELLOW);
        StdDraw.setFont(new Font("Arial", Font.PLAIN, 14));

        StdDraw.text(12, 0.25, message);

        StdDraw.show();
    }

    // Draw an individual grid
    public void drawGrid(Board board, int startX,
                         boolean showShips) {

        StdDraw.setFont(new Font("Arial", Font.PLAIN, 14));
        StdDraw.setPenColor(Color.WHITE);

        // Display row and column numbers
        for (int i = 0; i < 10; i++) {

            StdDraw.text(startX + i + 0.5,
                         11.4, "" + (i + 1));

            StdDraw.text(startX - 0.5,
                         10.5 - i, "" + (i + 1));
        }

        // Draw each square
        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                double x = startX + col + 0.5;
                double y = 10.5 - row;

                char square;

                // Show the player's ships
                if (showShips) {

                    square = board.getPlayerSquare(row, col);
                }

                // Hide the computer's ships
                else {

                    square = board.getSquare(row, col);
                }

                // Default ocean color
                StdDraw.setPenColor(new Color(25, 67, 94));

                // Display ships in gray
                if (square == 'S') {

                    StdDraw.setPenColor(Color.GRAY);
                }

                // Display hits in orange
                if (square == 'H') {

                    StdDraw.setPenColor(Color.ORANGE);

                    // Display destroyed ships in red
                    if (board.isShipSunk(row, col)) {

                        StdDraw.setPenColor(Color.RED);
                    }
                }

                // Draw the square
                StdDraw.filledSquare(x, y, 0.47);

                // Draw the square border
                StdDraw.setPenColor(new Color(70, 110, 140));
                StdDraw.square(x, y, 0.47);

                StdDraw.setPenColor(Color.WHITE);

                // Display a white dot for a miss
                if (square == 'M') {

                    StdDraw.filledCircle(x, y, 0.10);
                }

                // Display an X for a hit
                if (square == 'H') {

                    StdDraw.line(x - 0.2, y - 0.2,
                                 x + 0.2, y + 0.2);

                    StdDraw.line(x - 0.2, y + 0.2,
                                 x + 0.2, y - 0.2);
                }
            }
        }
    }

    // Display the final results
    public void resultScreen(boolean playerWon,
                             int moves, long seconds) {

        StdDraw.clear(new Color(10, 25, 41));

        StdDraw.setFont(new Font("Arial", Font.BOLD, 48));

        // Victory screen
        if (playerWon) {

            StdDraw.setPenColor(Color.GREEN);
            StdDraw.text(12, 11, "VICTORY!");

            StdDraw.setFont(new Font("Arial", Font.BOLD, 24));
            StdDraw.text(12, 9, "Enemy fleet destroyed!");
        }

        // Defeat screen
        else {

            StdDraw.setPenColor(Color.RED);
            StdDraw.text(12, 11, "DEFEAT!");

            StdDraw.setFont(new Font("Arial", Font.BOLD, 24));
            StdDraw.text(12, 9, "Your fleet has been destroyed!");
        }

        // Display final statistics
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.PLAIN, 24));

        StdDraw.text(12, 7, "Total moves: " + moves);

        StdDraw.text(12, 6, "Total time: " +
                seconds / 60 + "m " + seconds % 60 + "s");

        // Return to the home screen
        StdDraw.setPenColor(Color.YELLOW);
        StdDraw.setFont(new Font("Arial", Font.PLAIN, 20));

        StdDraw.text(12, 3,
                "Click anywhere to return to home screen");

        StdDraw.show();
    }
}
