package entity;

import java.util.ArrayList;
import java.util.List;

import type.Pair;

public class Board {

    // static class Pair {
    //     int row;
    //     int col;

    //     public Pair(int row, int col) {
    //         this.row = row;
    //         this.col = col;
    //     }
    // }

    public int size;
    public PlayingPiece[][] board;


    //constructor takes size of board
    public Board(int size) {
        this.size = size;
        board = new PlayingPiece[size][size];
    }

    // return true if piece was added successfully, false if the cell is already occupied
    public boolean addPiece(int ro, int col, PlayingPiece piece) {
        if (board[ro][col] == null) {
            board[ro][col] = piece;
            return true;
        }
        return false;
    }

    public List<Pair> getFreeCells(){
        List<Pair> freeCells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    Pair cell= new Pair(i,j);
                    freeCells.add(cell);
                }
            }
        }
        return freeCells;
    }


    public void printBoard(){
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if(board[i][j] != null){
                    System.out.print(board[i][j].getPieceType().name() + "   ");
                } else {
                    System.out.print("    ");
                }
                System.err.print("|");
            }
            System.out.println();
        }
    }

    public int getSize() {
        return size;
    }

    public PlayingPiece[][] getBoard() {
        return board;
    }

}
