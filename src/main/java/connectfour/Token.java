package connectfour;

import java.util.Scanner;

public class Token {

    private final Grid grid;

    public Token(Grid grid) {
        this.grid = grid;
    }

    public int getSelectedColumn(String currentPlayer) {
        Scanner scanner = new Scanner(System.in);
        int column = 0;
        String symbol = currentPlayer.equals(grid.getPlayer1()) ?
                grid.getSymbol1() : grid.getSymbol2();
        while (column < 1 || column > 7 || isColumnFull(column - 1)) {
            System.out.print("Joueur " + currentPlayer + " (" + symbol + "), entrez la colonne (1-7): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre entre 1 et 7.");
                scanner.next();
            }
            column = scanner.nextInt();
            if (column < 1 || column > 7) {
                System.out.println("Colonne invalide. Veuillez entrer un nombre entre 1 et 7.");
            } else if (isColumnFull(column - 1)) {
                System.out.println("La colonne est pleine. Veuillez choisir une autre colonne.");
                column = 0;
            }
        }
        return column;
    }

    private boolean isColumnFull(int column) {
        return grid.getGrid()[0][column] != null;
    }

    public void displayGrid() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print((grid.getGrid()[i][j] == null ? "." : grid.getGrid()[i][j]) + " ");
            }
            System.out.println();
        }
    }
}
