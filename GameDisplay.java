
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

    // Display the player and computer boards
    public void drawBoard(Board playerBoard, Board computerBoard,
                          int moves, long seconds, int playerSunk,
                          int computerSunk, String message) {

        StdDraw.clear(new Color(10, 25, 41));

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 32));

        StdDraw.text(12, 13.4, "BATTLESHIP");

        StdDraw.setFont(new Font("Arial", Font.BOLD, 18));

        StdDraw.text(4, 12.5, "Moves: " + moves);

        StdDraw.text(12, 12.5, "Time: " +
                String.format("%02d:%02d",
                seconds / 60, seconds % 60));

        StdDraw.text(6, 11.8, "YOUR FLEET");
        StdDraw.text(18, 11.8, "ENEMY FLEET");

        // Draw both boards
        drawGrid(playerBoard, 1, true);
        drawGrid(computerBoard, 13, false);

        StdDraw.setPenColor(Color.WHITE);

        StdDraw.text(6, 0.7,
                "Ships remaining: " + (5 - playerSunk));

        StdDraw.text(18, 0.7,
                "Ships remaining: " + (5 - computerSunk));

        StdDraw.setPenColor(Color.YELLOW);
        StdDraw.text(12, 0.2, message);

        StdDraw.show();
    }

    // Draw an individual board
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

        // Draw the squares
        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                double x = startX + col + 0.5;
                double y = 10.5 - row;

                char square;

                if (showShips) {

                    square = board.getPlayerSquare(row, col);
                }

                else {

                    square = board.getSquare(row, col);
                }

                // Ocean color
                StdDraw.setPenColor(new Color(25, 67, 94));

                // Player's ships
                if (square == 'S') {

                    StdDraw.setPenColor(Color.GRAY);
                }

                // Ship has been hit
                if (square == 'H') {

                    StdDraw.setPenColor(Color.ORANGE);

                    if (board.isShipSunk(row, col)) {

                        StdDraw.setPenColor(Color.RED);
                    }
                }

                StdDraw.filledSquare(x, y, 0.47);

                // Square border
                StdDraw.setPenColor(new Color(70, 110, 140));
                StdDraw.square(x, y, 0.47);

                StdDraw.setPenColor(Color.WHITE);

                // Display a miss
                if (square == 'M') {

                    StdDraw.filledCircle(x, y, 0.10);
                }

                // Display a hit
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

        if (playerWon) {

            StdDraw.setPenColor(Color.GREEN);
            StdDraw.text(12, 11, "VICTORY!");

            StdDraw.setFont(new Font("Arial", Font.BOLD, 24));
            StdDraw.text(12, 9, "Enemy fleet destroyed!");
        }

        else {

            StdDraw.setPenColor(Color.RED);
            StdDraw.text(12, 11, "DEFEAT!");

            StdDraw.setFont(new Font("Arial", Font.BOLD, 24));
            StdDraw.text(12, 9, "Your fleet has been destroyed!");
        }

        StdDraw.setPenColor(Color.WHITE);

        StdDraw.text(12, 7, "Total moves: " + moves);

        StdDraw.text(12, 6, "Total time: " +
                seconds / 60 + "m " + seconds % 60 + "s");

        StdDraw.setPenColor(Color.YELLOW);
        StdDraw.text(12, 3, "Click anywhere to play again");

        StdDraw.show();
    }
}
