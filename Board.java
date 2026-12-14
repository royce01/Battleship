=// Get the current state of a square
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