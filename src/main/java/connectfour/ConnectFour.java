package connectfour;

import java.util.Scanner;

public class ConnectFour {

    public static void main(String[] args) {
        displayMainMenu();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le nom du joueur 1: ");
        String player1 = scanner.nextLine();
        System.out.print("Entrez le nom du joueur 2: ");
        String player2 = scanner.nextLine();
        boolean quit = false;
        while (!quit) {
            Grid grid = new Grid(player1, player2);
            Token token = new Token(grid);
            Move move = new Move(grid, player1);
            boolean finishedGame = false;
            while (!finishedGame) {
                token.displayGrid();
                String currentPlayer = move.getCurrentPlayer();
                int column = token.getSelectedColumn(currentPlayer) - 1;  // Adjust column number
                finishedGame = move.makeMove(column);
            }
            token.displayGrid();
            quit = displayFinishedMenu();
        }
        System.out.println("Merci d'avoir joué à Puissance 4 !");
    }

    public static void displayMainMenu() {
        System.out.println("  ____        _                                _  _   ");
        System.out.println(" |  _ \\ _   _(_)___ ___  __ _ _ __   ___ ___  | || |  ");
        System.out.println(" | |_) | | | | / __/ __|/ _` | '_ \\ / __/ _ \\ | || |_ ");
        System.out.println(" |  __/| |_| | \\__ \\__ \\ (_| | | | | (_|  __/ |__   _|");
        System.out.println(" |_|    \\__,_|_|___/___/\\__,_|_| |_|\\___\\___|    |_|  ");
    }

    public static boolean displayFinishedMenu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Rejouer");
        System.out.println("2. Quitter");
        System.out.print("Choix: ");
        int choice = scanner.nextInt();
        return choice != 1;
    }
}

