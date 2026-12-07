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

        board.placeShip(2, 3);
        board.placeShip(2, 4);
        board.placeShip(2, 5);
        board.placeShip(2, 3, 3, "horizontal");
        board.placeShip(4, 5, 4, "vertical");

        board.displayBoard();
    }
}