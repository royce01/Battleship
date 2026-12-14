Battleship Game

This is my final project for CIS 284 (Computer Programming II). I decided to recreate the classic Battleship game using Java and the StdDraw library. My goal was to create a game that was not only functional but also interactive, visually appealing and enjoyable to play.

The game consists of two 10 by 10 boards, with five randomly placed ships on each board. The player competes against the computer, and the objective is to destroy all five of the enemy's ships before the computer destroys yours.

The game includes a welcome screen, background music, a timer, a move counter and a counter that displays the number of remaining ships. The computer initially attacks random squares, but once it successfully hits a ship, it begins targeting nearby squares. The game also prevents players from attacking the same square twice.

The program is divided into several classes:

- BattleshipGame.java - Controls the overall flow of the game.
- Board.java - Manages ship placement, attacks and the game board.
- Ship.java - Stores ship information and keeps track of damage.
- ComputerPlayer.java - Controls the computer's attack strategy.
- GameDisplay.java - Handles the graphical interface.
- SoundManager.java - Plays the background music.
- StdDraw.java - Provides graphics and mouse input functionality.

How to run the game:

Make sure Java is installed and all the required files are in the same folder.

Compile the program using:

javac *.java

Run the program using:

java BattleshipGame

Click the start button to begin the game. Click on any available square on the enemy board to attack. White dots represent misses, orange squares represent hits, and red squares represent destroyed ships. Once the game ends, the player can return to the home screen and start another game.

Some possible future improvements include multiplayer gameplay, manual ship placement, different difficulty levels and more advanced animations.

Through this project, I gained a better understanding of object-oriented programming, graphical interfaces, debugging, testing and how different classes interact with one another.

Created by Asher Royce Anthony
CIS 284 – Computer Programming II
Messiah University