package com.darckstar.tictactoe;

import java.util.Arrays;

public class Game {
    private final char[] board = new char[9];
    private char currentPlayer = 'x';
    private boolean finished = false;
    private char winner = '\0';

    public boolean Play(int position){
        if (finished){
            return false;
        }

        if (position < 0 || position >= board.length ){
            return false;
        }

        if (board[position] != '\0'){
            return false;
        }

        board[position] = currentPlayer;

        if (hasWon()){
            winner = currentPlayer;
            finished = true;
        } else if (isBoardFull()){
            finished = true;
        }else{
            switchPlayer();
        }

        return true;
    }

    private void switchPlayer(){
        currentPlayer = currentPlayer == 'X' ? '0' : 'X';

    }

    public boolean hasWon() {
        int [][] combinations ={
               //filas
                {0, 1, 2},
                {3, 4, 5},
                {6, 7, 8},
               //columnas
                {0, 3, 6},
                {1, 4, 7},
                {2, 5, 8},

               //diagonales
                {0, 4, 8},
                {2, 4, 6}
        };

        for (int[] combination : combinations){
            char a = board[combination[0]];
            char b = board[combination[1]];
            char c = board[combination[2]];

            if (a != '\0' && a == b && b == c){
                return true;
            }

        }

        return false;
    }

    private boolean isBoardFull(){
        for (char cell : board){
            if (cell == '\0'){
                return false;
            }
        }
        return true;
    }

    public char getCell(int position){
        return board[position];
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public char getWinner() {
        return winner;
    }

    public boolean isFinished() {
        return finished;
    }

    public boolean isDraw() {
        return finished && winner == '\0';

    }

    public void reset(){
        Arrays.fill(board, '\0');

        currentPlayer = 'X';
        finished = false;
        winner = '\0';
    }
}