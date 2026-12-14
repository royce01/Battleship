//ASHER ROYCE ANTHONY
public class Board {

    private char[][] boardGameGrid;
    private Ship[][] shipGrid;

    // Sets the board with '#'
    public Board() {
        boardGameGrid = new char[10][10];
        shipGrid = new Ship[10][10];

        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                boardGameGrid[row][col] = '#';
            }
        }
    }

    // Displaying the board
    public void displayBoard() {
        System.out.println("\n   1 2 3 4 5 6 7 8 9 10");

        for (int row = 0; row < 10; row++) {
            System.out.printf("%-3d", row + 1);

            for (int col = 0; col < 10; col++) {

                if (boardGameGrid[row][col] == 'S') {
                    System.out.print("# ");
                }

                else {
                    System.out.print(boardGameGrid[row][col] + " ");
                }
            }

            System.out.println();
        }
    }

    // Putting ships vertically and horizontally
    public boolean placeShip(int row, int col, Ship ship, String direction) {

        int length = ship.getLength();

        // Check if the starting position is valid
        if (row < 0 || row >= 10 || col < 0 || col >= 10) {
            System.out.println("Invalid position!");
            return false;
        }

        // Check if the ship length is valid
        if (length <= 0) {
            System.out.println("Invalid ship length!");
            return false;
        }

        // Check if the direction is valid
        if (!direction.equals("horizontal") && !direction.equals("vertical")) {
            System.out.println("Invalid direction!");
            return false;
        }

        // Check if the ship fits on the board
        if (direction.equals("horizontal") && length > 10 - col) {
            System.out.println("Ship does not fit!");
            return false;
        }

        if (direction.equals("vertical") && length > 10 - row) {
            System.out.println("Ship does not fit!");
            return false;
        }

        // Check if the spaces are already occupied
        for (int i = 0; i < length; i++) {

            if (direction.equals("horizontal")) {
                if (boardGameGrid[row][col + i] != '#') {
                    System.out.println("There is already a ship there!");
                    return false;
                }
            }

            else if (direction.equals("vertical")) {
                if (boardGameGrid[row + i][col] != '#') {
                    System.out.println("There is already a ship there!");
                    return false;
                }
            }
        }

        // Place the ship
        for (int i = 0; i < length; i++) {

            if (direction.equals("horizontal")) {
                boardGameGrid[row][col + i] = 'S';
                shipGrid[row][col + i] = ship;
            }

            else if (direction.equals("vertical")) {
                boardGameGrid[row + i][col] = 'S';
                shipGrid[row + i][col] = ship;
            }
        }

        System.out.println("Ship placed successfully!");
        return true;
    }

    // Attacking a position on the board
    public boolean attack(int row, int col) {

        // Check if the position is valid
        if (row < 0 || row >= 10 || col < 0 || col >= 10) {
            System.out.println("Invalid position!");
            return false;
        }

        // Check if this position was already attacked
        if (boardGameGrid[row][col] == 'H' || boardGameGrid[row][col] == 'M') {
            System.out.println("You already attacked this position!");
            return false;
        }

        // Get the ship at the attacked position
        Ship ship = shipGrid[row][col];

        // Check if there is a ship
        if (ship == null) {
            boardGameGrid[row][col] = 'M';
            System.out.println("Miss!");
        }

        else {
            boardGameGrid[row][col] = 'H';
            ship.hit();
            System.out.println("Hit!");

            // Check if the ship has sunk
            if (ship.isSunk()) {
                System.out.println(ship.getName() + " has sunk!");
            }
        }

        return true;
    }

    // Get the current state of a square for StdDraw
    public char getSquare(int row, int col) {

        if (boardGameGrid[row][col] == 'S') {
            return '#';
        }

        return boardGameGrid[row][col];
    }

    // Check if a ship has sunk
    public boolean isShipSunk(int row, int col) {

        Ship ship = shipGrid[row][col];

        if (ship == null) {
            return false;
        }

        return ship.isSunk();
    }

    // Display the player's own ships
    public char getPlayerSquare(int row, int col) {

        return boardGameGrid[row][col];
    }

    // Check if a position has already been attacked
    public boolean isAttacked(int row, int col) {

        if (boardGameGrid[row][col] == 'H' ||
            boardGameGrid[row][col] == 'M') {

            return true;
        }

        return false;
    }

    // Check if all ships have been destroyed
    public boolean allShipsSunk() {

        for (int row = 0; row < 10; row++) {

            for (int col = 0; col < 10; col++) {

                if (boardGameGrid[row][col] == 'S') {
                    return false;
                }
            }
        }

        return true;
    }

        // Get the ship at a specific position
    public Ship getShip(int row, int col) {

        return shipGrid[row][col];
    }
}