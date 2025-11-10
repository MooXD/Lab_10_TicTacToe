import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];
    private static int moveCnt = 0;

    public static void main(String[] args) {
        Scanner safeInput = new Scanner(System.in);
        boolean playingAgain;

        do {
            String player = "X";
            int row, col = 0;
            clearBoard();

            while (true) {
                display();

                System.out.print("Enter Move for " + player);
                row = SafeInput.getRangedInt(safeInput, "Enter Row", 1, ROWS);
                col = SafeInput.getRangedInt(safeInput, "Enter Col", 1, COLS);

                row--;
                col--;

                if (isValidMove(row, col)) {
                    board[row][col] = player;
                    moveCnt++;
                    if (isWin(player)) {
                        display();
                        System.out.println(player + " wins!");
                        break;
                    } else if (isTie()) {
                        display();
                        System.out.println("It's a draw!");
                        break;
                    }
                    //toggle current player
                    player = player.equals("X") ? "O" : "X";
                } else {
                    System.out.println("Invalid move. Try again.");
                }
            }

            playingAgain = SafeInput.getYNConfirm(safeInput, "Play again? [Y/N] ");

        } while (playingAgain);

        System.out.println("Thanks for playing!");
    }

    private static void clearBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col] = " ";
            }
        }
        moveCnt = 0;
    }

    private static void display() {
        for (int row = 0; row < ROWS; row++) {
            System.out.print("|");
            for (int col = 0; col < COLS; col++) {
                System.out.print(board[row][col]);
                System.out.print("|");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROWS; row++) {
            if (board[row][0].equals(player) && board[row][1].equals(player) && board[row][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int col = 0; col < COLS; col++) {
            if (board[0][col].equals(player) && board[1][col].equals(player) && board[2][col].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
            return true;
        }
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) {
            return true;
        }
        return false;
    }

    private static boolean isTie() {
        return moveCnt == 9;
    }
}