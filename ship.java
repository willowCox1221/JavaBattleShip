public class ship {
    private int length;
    private int hits;

    public ship(int length) {
        this.length = length;
        this.hits = 0;
    }

    public void hit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= length;
    }
}
