
public class Board {

    private char[][] boardGameGrid;

    public Board() {
        boardGameGrid = new char[10][10];

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                boardGameGrid[row][col] = '#';
            }
        }
    }

    // displaying the board
    public void displayBoard() {
        System.out.println("\n   1 2 3 4 5 6 7 8 9 10");

        for (int row = 0; row < 10; row++) {
            System.out.printf("%-3d", row + 1);

            for (int col = 0; col < 10; col++) {
                System.out.print(boardGameGrid[row][col] + " ");
            }

            System.out.println();
        }
    }

    // placing the ships on the board
    public void placeShip(int row, int col) {
        boardGameGrid[row][col] = 'S';
    }
}
