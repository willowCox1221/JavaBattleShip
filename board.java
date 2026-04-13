public class board {
    private char[][] grid;
    private int size;


    public board(int size) {
        this.size = size;
        grid = new char[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = '~';
            }
        }
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean placeShip(int x, int y, int length, char orientation) {
        if (orientation == 'H') {
            if (y + length > size) return false;
            for (int i = 0; i < length; i++) {
                if (grid[x][y + i] != '~') return false;
            }
            for (int i = 0; i < length; i++) {
                grid[x][y + i] = 'S';
            }
        } else if (orientation == 'V') {
            if (x + length > size) return false;
            for (int i = 0; i < length; i++) {
                if (grid[x + i][y] != '~') return false;
            }
            for (int i = 0; i < length; i++) {
                grid[x + i][y] = 'S';
            }
        } else {
            return false;
        }
        return true;
    }

    public boolean attack(int x, int y) {
        if (grid[x][y] == 'S') {
            grid[x][y] = 'X';
            return true;
        } else if (grid[x][y] == '~') {
            grid[x][y] = 'O';
            return false;
        }
        return false;
    }

    public boolean allShipsSunk() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == 'S') {
                    return false;
                }
            }
        }
        return true;
    }
}
