import java.util.Scanner;
public class NQueen {

    static int N;
    static int[][] board;

    // Function to check whether a queen can be placed
    static boolean isSafe(int row, int col) {

        // Check left side of current row
        for (int i = 0; i < col; i++) {
            if (board[row][i] == 1)
                return false;
        }
        // Check upper-left diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1)
                return false;
        }
        // Check lower-left diagonal
        for (int i = row, j = col; i < N && j >= 0; i++, j--) {
            if (board[i][j] == 1)
                return false;
        }
        return true;
    }
    // Function to solve N-Queen problem
    static boolean solveNQueen(int col) {
        // Base case: All queens placed
        if (col >= N)
            return true;
        // Try placing queen in every row
        for (int i = 0; i < N; i++) {
            if (isSafe(i, col)) {
                board[i][col] = 1;
                if (solveNQueen(col + 1))
                    return true;
                // Backtrack
                board[i][col] = 0;
            }
        }
        return false;
    }
    // Function to print solution
    static void printBoard() {
        System.out.println("\nSolution:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i][j] == 1)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        N = sc.nextInt();

        board = new int[N][N];

        if (solveNQueen(0))
            printBoard();
        else
            System.out.println("No solution exists.");

        sc.close();
    }
}