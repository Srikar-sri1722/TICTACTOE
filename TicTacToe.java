import java.util.Scanner;

/*
 * Simple Tic Tac Toe game (3x3)
 * Two players take turns until one wins or the game ends in a draw
 */
public class TicTacToe {

    // 3x3 game grid
    static char[][] gameGrid = new char[3][3];

    // Scanner for user input
    static Scanner input = new Scanner(System.in);

    // Player names
    static String namePlayerX;
    static String namePlayerO;

    public static void main(String[] args) {

        System.out.println("🎮 Welcome to Tic Tac Toe!");

        // Take player names
        System.out.print("Enter name for Player X: ");
        namePlayerX = input.nextLine();

        System.out.print("Enter name for Player O: ");
        namePlayerO = input.nextLine();

        // Game instructions
        System.out.println("\nInstructions:");
        System.out.println("- Board size is 3x3");
        System.out.println("- Enter row and column (0 to 2)");
        System.out.println("- " + namePlayerX + " = X");
        System.out.println("- " + namePlayerO + " = O");

        boolean wantToPlayAgain;

        // Main game loop
        do {
            resetBoard();
            startGame();

            System.out.print("\nDo you want to play again? (yes/no): ");
            wantToPlayAgain = input.next().equalsIgnoreCase("yes");
            input.nextLine(); // clear input buffer
        } while (wantToPlayAgain);

        System.out.println("Thanks for playing! 👋");
    }

    // Fill the board with empty spaces
    static void resetBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                gameGrid[row][col] = ' ';
            }
        }
    }

    // Controls the flow of a single game
    static void startGame() {
        char activePlayer = 'X';
        boolean isGameOver = false;

        while (!isGameOver) {
            displayBoard();
            takePlayerInput(activePlayer);

            // Check if current player won
            if (hasWon(activePlayer)) {
                displayBoard();
                System.out.println("🎉 " + getName(activePlayer) + " wins!");
                isGameOver = true;
            }
            // Check for draw
            else if (boardIsFull()) {
                displayBoard();
                System.out.println("🤝 It's a draw!");
                isGameOver = true;
            }
            // Switch player
            else {
                activePlayer = (activePlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Handle player move input
    static void takePlayerInput(char symbol) {
        int chosenRow, chosenCol;

        while (true) {
            System.out.print(getName(symbol) + " (" + symbol + "), enter row and column: ");

            // Validate row input
            if (!input.hasNextInt()) {
                System.out.println("❌ Invalid input. Enter numbers only.");
                input.nextLine();
                continue;
            }
            chosenRow = input.nextInt();

            // Validate column input
            if (!input.hasNextInt()) {
                System.out.println("❌ Invalid input. Enter numbers only.");
                input.nextLine();
                continue;
            }
            chosenCol = input.nextInt();
            input.nextLine(); // clear buffer

            // Check if move is allowed
            if (isMoveAllowed(chosenRow, chosenCol)) {
                gameGrid[chosenRow][chosenCol] = symbol;
                break;
            } else {
                System.out.println("❌ Invalid move. Cell occupied or out of bounds.");
            }
        }
    }

    // Check if selected cell is valid
    static boolean isMoveAllowed(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               gameGrid[row][col] == ' ';
    }

    // Check all winning conditions
    static boolean hasWon(char symbol) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((gameGrid[i][0] == symbol && gameGrid[i][1] == symbol && gameGrid[i][2] == symbol) ||
                (gameGrid[0][i] == symbol && gameGrid[1][i] == symbol && gameGrid[2][i] == symbol)) {
                return true;
            }
        }

        // Check diagonals
        return (gameGrid[0][0] == symbol && gameGrid[1][1] == symbol && gameGrid[2][2] == symbol) ||
               (gameGrid[0][2] == symbol && gameGrid[1][1] == symbol && gameGrid[2][0] == symbol);
    }

    // Check if board has no empty cells
    static boolean boardIsFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (gameGrid[row][col] == ' ')
                    return false;
            }
        }
        return true;
    }

    // Print horizontal separator line
    static void printLine(int size) {
        System.out.print("  ");
        for (int i = 0; i < size; i++) {
            System.out.print("+---");
        }
        System.out.println("+");
    }

    // Display the current board
    static void displayBoard() {
        int size = gameGrid.length;

        System.out.println("\nCurrent Board:");
        System.out.print("    ");
        for (int i = 0; i < size; i++) {
            System.out.print(i + "   ");
        }
        System.out.println();

        printLine(size);

        for (int row = 0; row < size; row++) {
            System.out.print(row + " ");
            for (int col = 0; col < size; col++) {
                System.out.print("| " + gameGrid[row][col] + " ");
            }
            System.out.println("|");
            printLine(size);
        }
    }

    // Return player name based on symbol
    static String getName(char symbol) {
        return (symbol == 'X') ? namePlayerX : namePlayerO;
    }
}
