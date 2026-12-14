import java.awt.Color;
import java.awt.Font;

public class GameDisplay {

    public GameDisplay() {

        StdDraw.setCanvasSize(720, 840);
        StdDraw.setXscale(0, 12);
        StdDraw.setYscale(0, 14);
        StdDraw.setTitle("Battleship");
        StdDraw.enableDoubleBuffering();
    }

        public void drawBoard(Board board, int moves,
                          long seconds, int shipsSunk) {

        StdDraw.clear(new Color(10, 25, 41));

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 32));
        StdDraw.text(6, 13.4, "BATTLESHIP");

        StdDraw.setFont(new Font("Arial", Font.BOLD, 18));

        StdDraw.text(2, 12.5, "Moves: " + moves);
        StdDraw.text(6, 12.5, "Time: " + seconds);
        StdDraw.text(10, 12.5, "Sunk: " + shipsSunk + "/5");

        // Display row and column numbers
        for (int i = 0; i < 10; i++) {

            StdDraw.text(i + 1.5, 11.4, "" + (i + 1));
            StdDraw.text(0.5, 10.5 - i, "" + (i + 1));
        }

                // Draw the board
        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                double x = col + 1.5;
                double y = 10.5 - row;

                char square = board.getSquare(row, col);

                StdDraw.setPenColor(new Color(25, 67, 94));

                if (square == 'H') {

                    StdDraw.setPenColor(Color.ORANGE);

                    if (board.isShipSunk(row, col)) {

                        StdDraw.setPenColor(Color.RED);
                    }
                }

                StdDraw.filledSquare(x, y, 0.47);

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

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.text(6, 0.5, "Click a square to attack!");

        StdDraw.show();
    }

        public void victoryScreen(int moves, long seconds) {

        StdDraw.clear(new Color(10, 25, 41));

        StdDraw.setPenColor(Color.GREEN);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 40));
        StdDraw.text(6, 10, "VICTORY!");

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 24));

        StdDraw.text(6, 8, "All five ships have been sunk!");
        StdDraw.text(6, 6.5, "Total moves: " + moves);
        StdDraw.text(6, 5.5, "Total time: " + seconds + " seconds");

        double accuracy = (17.0 / moves) * 100;

        StdDraw.text(6, 4.5, "Accuracy: " +
                String.format("%.2f", accuracy) + "%");

        StdDraw.text(6, 2, "Click to play again");

        StdDraw.show();
    }
}