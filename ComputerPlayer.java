//ASHER ROYCE ANTHONY
import java.util.Random;
import java.util.ArrayList;

public class ComputerPlayer {

    private Random random;

    public ComputerPlayer() {

        random = new Random();
    }

    // Computer attacks the player's board
    public void attack(Board playerBoard) {

        ArrayList<int[]> targets = new ArrayList<int[]>();

        // Look for ships that have been hit but not sunk
        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                if (playerBoard.getPlayerSquare(row, col) == 'H'
                        && !playerBoard.isShipSunk(row, col)) {

                    // Check nearby squares
                    addTarget(playerBoard, targets, row - 1, col);
                    addTarget(playerBoard, targets, row + 1, col);
                    addTarget(playerBoard, targets, row, col - 1);
                    addTarget(playerBoard, targets, row, col + 1);
                }
            }
        }

        int row;
        int col;

        // Target mode
        if (!targets.isEmpty()) {

            int[] target = targets.get(
                    random.nextInt(targets.size()));

            row = target[0];
            col = target[1];
        }

        // Hunt mode
        else {

            do {

                row = random.nextInt(10);
                col = random.nextInt(10);

            } while (playerBoard.isAttacked(row, col));
        }

        // Attack the selected position
        System.out.println("Computer attacks row " +
                (row + 1) + ", column " + (col + 1));

        playerBoard.attack(row, col);
    }

    // Check if a nearby square is a valid target
    public void addTarget(Board board,
                          ArrayList<int[]> targets,
                          int row, int col) {

        // Check if the position is inside the board
        if (row >= 0 && row < 10 &&
            col >= 0 && col < 10) {

            // Check if the square has already been attacked
            if (!board.isAttacked(row, col)) {

                targets.add(new int[] {row, col});
            }
        }
    }
}
