//ASHER ROYCE ANTHONY
public class Ship {

    private String name;
    private int length;
    private int hits;

    public Ship(String name, int length) {
        this.name = name;
        this.length = length;
        this.hits = 0;
    }

    //get name
    public String getName() {
        return name;
    }

    //get length
    public int getLength() {
        return length;
    }

    // hits++ on the ship if targeted
    public void hit() {
        hits++;
    }

    public boolean isSunk() {
        return hits == length;
    }
}