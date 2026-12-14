import java.awt.Color;
import java.awt.Font;

public class GameDisplay {

    public GameDisplay() {

        StdDraw.setCanvasSize(720, 840);
        StdDraw.setXscale(0, 12);
        StdDraw.setYscale(0, 14);
        StdDraw.setTitle("Battleship");
        StdDraw.enableDoubleBuffering();
    }