public class Ship {

    private String name;
    private int length;
    private int hits;

    public Ship(String name, int length) {
        this.name = name;
        this.length = length;
        this.hits = 0;
    }

    public String getName() {
        return name;
    }

    public int getLength() {
        return length;
    }

    public void hit() {
        hits++;
    }

    public boolean isSunk() {
        return hits == length;
    }
}