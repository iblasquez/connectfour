package connectfour;

public class Grid {

    private final String[][] grid = new String[6][7];
    private final String player1, player2;
    private final String symbol1 = "X", symbol2 = "O";

    public Grid(String player1, String player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public String[][] getGrid() {
        return grid;
    }

    public String getPlayer1() {
        return player1;
    }

    public String getPlayer2() {
        return player2;
    }

    public String getSymbol1() {
        return symbol1;
    }

    public String getSymbol2() {
        return symbol2;
    }

    public boolean dropToken(int column, String player) {
        for (int i = 5; i >= 0; i--) {
            if (grid[i][column] == null) {
                grid[i][column] = player.equals(player1) ? symbol1 : symbol2;
                return true;
            }
        }
        return false;
    }

    public boolean checkVictory() {
        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 7; column++) {
                if (grid[row][column] != null) {
                    if (checkAlignment(row, column, 1, 0) ||
                            checkAlignment(row, column, 0, 1) ||
                            checkAlignment(row, column, 1, 1) ||
                            checkAlignment(row, column, 1, -1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean checkAlignment(int row, int column, int dRow, int dColumn) {
        String player = grid[row][column];
        for (int i = 1; i < 4; i++) {
            int newRow = row + dRow * i;
            int newColumn = column + dColumn * i;
            if (newRow < 0 || newRow >= 6 || newColumn < 0 || newColumn >= 7 ||
                    grid[newRow][newColumn] == null || !grid[newRow][newColumn].equals(player)) {
                return false;
            }
        }
        return true;
    }

    public boolean isDraw() {
        for (int i = 0; i < 7; i++) {
            if (grid[0][i] == null) {
                return false;
            }
        }
        return true;
    }
}
