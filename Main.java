import java.util.*;

public class Main {
    
    // 3x3 Grid: 0=Empty, 1=X, 2=O
    static int a[][] = new int[3][3];
    static boolean turn; // false=Player1, true=Player2
    static boolean playAgain;

    /**
     * Prints the game board to the console.
     * Replaces internal integers (0,1,2) with visual symbols (-, X, O).
     */
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j] == 0) {
                    System.out.print("- ");
                } else if (a[i][j] == 1) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Checks the board for a winner.
     * @return 1 (Player 1 wins), 2 (Player 2 wins), 3 (Draw), 0 (Game continues)
     */
    static int win() {
        int i = 0, j = 0;
        
        // Check Rows and Columns
        for (i = 0; i < 3; i++) {
            // Check Row
            if (a[i][0] == a[i][1] && a[i][1] == a[i][2] && a[i][0] != 0) {
                return a[i][0];
            } 
            // Check Column (Logic optimized to check column 'i')
            else if (a[0][i] == a[1][i] && a[1][i] == a[2][i] && a[0][i] != 0) {
                return a[0][i];
            }
        }
        
        // Check Diagonals
        if (a[0][0] == a[1][1] && a[1][1] == a[2][2] && a[1][1] != 0) {
            return a[1][1];
        } else if (a[2][0] == a[1][1] && a[1][1] == a[0][2] && a[1][1] != 0) {
            return a[1][1];
        }

        // Check for Draw (Search for any empty cells)
        search_area:
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                if (a[i][j] == 0) {
                    break search_area;
                }
            }
        }
        
        // If loops complete without finding 0, it's a draw
        if (i == 3 && j == 3) {
            return 3;
        }
        return 0;
    }

    /**
     * Processes player input.
     * Validates bounds (0-2) and checks if the cell is empty.
     */
    static void input(int x, int y, int val) {
        if (x >= 0 && y >= 0 && x < 3 && y < 3) {
            if (a[x][y] == 0) {
                a[x][y] = val;
                turn = !turn; // Switch turn only on valid move
            } else {
                char p = (a[x][y] == 1) ? 'X' : 'O';
                System.out.println("Cell already occupied by " + p + ".");
            }
        } else {
            System.out.println("Enter valid location (0-2).");
        }
    }

    /**
     * Resets the board for a new game.
     * Sets all grid values to 0.
     */
    static void empty() {
        int i, j;
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 3; j++) {
                a[i][j] = 0;
            }
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int x, y;

        System.out.println("=== TIC TAC TOE ===");

        // Get Player Names
        System.out.print("Enter Player 1 Name (X): ");
        String p1 = s.next();
        System.out.print("Enter Player 2 Name (O): ");
        String p2 = s.next();

        // Display Instructions
        System.out.println("\nInstructions: Enter row and column (0, 1, or 2) separated by space.");
        System.out.println("Example: '1 1' is the center.\n");

        // Main Game Loop
        do {
            turn = false; // Reset to Player 1
            empty();      // Clear board

            // Single Match Loop
            do {
                if (!turn) {
                    System.out.println(p1 + " (X) turn :");
                    x = s.nextInt();
                    y = s.nextInt();
                    input(x, y, 1);
                } else {
                    System.out.println(p2 + " (O) turn : ");
                    x = s.nextInt();
                    y = s.nextInt();
                    input(x, y, 2);
                }
                printBoard();
                System.out.println();
            } while (win() == 0);

            // Announce Winner
            if (win() == 3) {
                System.out.println("Game Tie.");
            } else {
                if (win() == 1) {
                    System.out.println("Congratulations! " + p1 + " has won the game!");
                } else {
                    System.out.println("Congratulations! " + p2 + " has won the game!");
                }
            }

            // Play Again Prompt
            System.out.println("Do you want to play again? (y/n)");
            char play = s.next().charAt(0);
            playAgain = (play == 'y' || play == 'Y');

        } while (playAgain);
        
        System.out.println("Thanks for playing!");
    }
}
