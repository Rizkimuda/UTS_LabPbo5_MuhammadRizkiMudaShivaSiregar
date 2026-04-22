package jawaban3;

import java.util.Random;

public class LotreBoard {
    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;

    public LotreBoard() {
        board = new char[4][5];
        revealed = new boolean[4][5];
        data = new int[4][5];
    }

    public void generateBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                data[i][j] = 0;
                revealed[i][j] = false;
            }
        }

        Random rand = new Random();
        int bombCount = 0;
        while (bombCount < 2) {
            int row = rand.nextInt(4);
            int col = rand.nextInt(5);
            if (data[row][col] == 0) {
                data[row][col] = 1;
                bombCount++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        if (row < 0 || row >= 4 || col < 0 || col >= 5) {
            System.out.println("Tebakan di luar area lotre!");
            return true;
        }

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            board[row][col] = 'X';
            return false;
        } else {
            board[row][col] = 'O';
            System.out.println("Kotak Aman");
            return true;
        }
    }

    public boolean isGameOver() {
        int safeOpened = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (revealed[i][j] && data[i][j] == 1) {
                    return true;
                }
                if (revealed[i][j] && data[i][j] == 0) {
                    safeOpened++;
                }
            }
        }

        return safeOpened == 18;
    }

    public void revealAll() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if(data[i][j] == 1) {
                    board[i][j] = 'X';
                } else {
                    board[i][j] = 'O';
                }
            }
        }
    }
}