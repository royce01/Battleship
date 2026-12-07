import java.util.Scanner;

public class BattleshipGame {
    public static void main(String[] args) {

        BattleshipGame game = new BattleshipGame();
        game.start();

    }


    public void start()
    {
        System.out.println("------------------------");
        System.out.println("WELCOME TO BATTLESHIP!!!");
        System.out.println("------------------------");
        
        Board board = new Board();
        board.displayBoard();

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the row for your Cruiser which is 3 holes long");
        int row = input.nextInt();

        System.out.println("Enter the column for your Cruiser which is 3 holes long:");
        int col = input.nextInt();

        System.out.println("Enter the direction (horizontal/vertical):");
        String direction = input.next();

        board.placeShip(row - 1, col - 1, 3, direction);

        //board.placeShip(2, 3);
        //board.placeShip(2, 4);
        //board.placeShip(2, 5);
        //board.placeShip(2, 3, 3, "horizontal");
        //board.placeShip(4, 5, 4, "vertical");

        board.displayBoard();
    }
}