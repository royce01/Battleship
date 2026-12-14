import java.util.Random;

public class ComputerPlayer {

    private Random random;

    // Constructor 
    public ComputerPlayer() {

        random = new Random();
    }

    // Computer randomly attacks the player's board
    public void attack(Board playerBoard) {

        int row;
        int col;

        // Find a position that has not been attacked
        do {

            row = random.nextInt(10);
            col = random.nextInt(10);

        } while (playerBoard.isAttacked(row, col));

        // Attack the selected position
        System.out.println("Computer attacks row " +
                (row + 1) + ", column " + (col + 1));

        playerBoard.attack(row, col);
    }
}
