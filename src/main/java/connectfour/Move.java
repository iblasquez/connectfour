package connectfour;

public class Move {

    private final Grid grid;
    private String currentPlayer;

    public Move(Grid grid, String initialPlayer) {
        this.grid = grid;
        this.currentPlayer = initialPlayer;
    }

    public boolean makeMove(int column) {
        boolean success = grid.dropToken(column, currentPlayer);
        if (success) {
            if (grid.checkVictory()) {
                System.out.println("Le joueur " + currentPlayer + " gagne !");
                return true;
            } else if (grid.isDraw()) {
                System.out.println("La partie est une égalité !");
                return true;
            } else {
                currentPlayer = (currentPlayer.equals(grid.getPlayer1())) ? grid.getPlayer2() : grid.getPlayer1();
            }
        }
        return false;
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }
}
               
