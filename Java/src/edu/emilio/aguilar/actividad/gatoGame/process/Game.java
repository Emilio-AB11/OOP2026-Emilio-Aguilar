package edu.emilio.aguilar.actividad.gatoGame.process;

import java.util.Arrays;

public class Game {
    private final char[][] board = new char[3][3];
    private char current = 'X'; // turno actual

    public enum Mode { PVP, CPU }

    public Game() {
        reset();
    }

    public void reset() {
        for (char[] row : board) Arrays.fill(row, ' ');
        current = 'X';
    }

    public char[][] snapshot() {
        char[][] copy = new char[3][3];
        for (int r = 0; r < 3; r++) System.arraycopy(board[r], 0, copy[r], 0, 3);
        return copy;
    }

    public boolean isEmpty(int r, int c) {
        validate(r, c);
        return board[r][c] == ' ';
    }

    public boolean place(int r, int c, char mark) {
        validate(r, c);
        if (mark != 'X' && mark != 'O') return false;
        if (!isEmpty(r, c)) return false;
        board[r][c] = mark;
        return true;
    }

    public char winner() {

        for (int r = 0; r < 3; r++) {
            if (board[r][0] != ' ' && board[r][0]==board[r][1] && board[r][1]==board[r][2])
                return board[r][0];
        }

        for (int c = 0; c < 3; c++) {
            if (board[0][c] != ' ' && board[0][c]==board[1][c] && board[1][c]==board[2][c])
                return board[0][c];
        }

        if (board[0][0] != ' ' && board[0][0]==board[1][1] && board[1][1]==board[2][2]) return board[0][0];
        if (board[0][2] != ' ' && board[0][2]==board[1][1] && board[1][1]==board[2][0]) return board[0][2];
        return ' ';
    }

    public boolean isFull() {
        for (int r=0;r<3;r++) for (int c=0;c<3;c++)
            if (board[r][c]==' ') return false;
        return true;
    }

    public boolean isGameOver() {
        return winner()!=' ' || isFull();
    }

    public char getCurrent() { return current; }

    public void switchTurn() {
        current = (current == 'X') ? 'O' : 'X';
    }

    private void validate(int r, int c) {
        if (r<0 || r>=3 || c<0 || c>=3) throw new IllegalArgumentException("Fuera de rango: ("+r+","+c+")");
    }
}