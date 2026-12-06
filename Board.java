
public class Board {

    private char[][] boardGameGrid;

    public Board() {
        boardGameGrid = new char[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                boardGameGrid[i][j] = '$';
            }
        }
    }

    
    public void displayBoard() {
        System.out.println("\n   A 2 3 4 5 6 7 8 9 10");

        for (int i = 0; i < 10; i++) {
            System.out.printf("%-3d", i + 1);

            for (int j = 0; j < 10; j++) {
                System.out.print(boardGameGrid[i][j] + " ");
            }

            System.out.println();
        }
    }
}