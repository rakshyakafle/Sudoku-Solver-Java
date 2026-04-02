import java.io.File;
import java.util.Scanner;

public class SudokuSolver {
    public static void main(String[] args) {
        // Since you are running from the 'src' folder in your terminal
        String fileName = "FiftySudokuPuzzles.txt";
        long totalSum = 0;
        int count = 0;

        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNext()) {
                int[][] board = new int[9][9];
                int cellsFilled = 0;

                // Read exactly 81 symbols (numbers or dashes) to form one puzzle
                while (cellsFilled < 81 && scanner.hasNext()) {
                    String token = scanner.next();
                    for (char c : token.toCharArray()) {
                        if (Character.isDigit(c)) {
                            board[cellsFilled / 9][cellsFilled % 9] = c - '0';
                        } else if (c == '-') {
                            board[cellsFilled / 9][cellsFilled % 9] = 0;
                        } else {
                            continue; // Skip any other characters
                        }
                        cellsFilled++;
                    }
                }

                if (cellsFilled == 81 && solve(board)) {
                    // Extract the 3-digit number from the top-left corner
                    int cornerValue = (board[0][0] * 100) + (board[0][1] * 10) + board[0][2];
                    totalSum += cornerValue;
                    count++;
                }
            }
            System.out.println("Puzzles Solved: " + count);
            System.out.println("ANSWER FOR QUESTION 1: " + totalSum);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static boolean solve(int[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (isValid(board, row, col, num)) {
                            board[row][col] = num;
                            if (solve(board)) return true;
                            board[row][col] = 0; // Backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isValid(int[][] board, int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num || board[i][col] == num) return false;
            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == num) return false;
        }
        return true;
    }
}