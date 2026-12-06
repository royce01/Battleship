public class BattleshipGame {
    public static void main(String[] args) {
        BattleshipGame game = new BattleshipGame();
        game.start();
    }


    public void start()
    {
        System.out.println("WELCOME TO BATTLESHIP");
        
        Board board = new Board();
        board.displayBoard();
    }
}