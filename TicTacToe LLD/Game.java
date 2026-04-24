import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import entity.Board;
import entity.Player;
import entity.PlayingPieceO;
import entity.PlayingPieceX;
import type.GameStatusType;
import type.Pair;
import type.PieceType;

public class Game {
    Deque<Player> players;
    public Board board;
    Player winner;

    public void initializeGame(){

        // currently for 2 players

        players= new LinkedList<>();

        PlayingPieceO cross= new PlayingPieceO();
        Player player1= new Player("Player 1", cross);

        PlayingPieceX circle= new PlayingPieceX();
        Player player2= new Player("Player 2", circle);
        players.add(player1);
        players.add(player2);
        
        //currently for 3*3 board
        board= new Board(3);
    }


    @SuppressWarnings("resource")
    public GameStatusType startGame(){

        boolean noWinner= true;
        winner = null;
        Scanner sc= new Scanner(System.in);

        while(noWinner){
            Player currentPlayer= players.removeFirst();

            board.printBoard();

            // find free cells after every move 
            List<Pair> freeCells= board.getFreeCells();
            if(freeCells.isEmpty()){
                // since free cells are empty thus we cant decide yet if there is a winner or not
                noWinner= false;
                continue;
            }

            // take input fromm  player
            System.err.print("Player " + currentPlayer.name + ", enter your move (row , column): ");
            String s= sc.nextLine();
            String[] move= s.split(",");
            int inputRow= Integer.valueOf(move[0]);
            int inputCol= Integer.valueOf(move[1]);

            boolean isValidMove= board.addPiece(inputRow, inputCol, currentPlayer.playingPiece);

            if(!isValidMove){
                System.err.println("Invalid move, try again");
                // add the current player  back to first for retry
                players.addFirst(currentPlayer);
                continue;
            }

            players.addLast(currentPlayer);

            //check if there is a winner after every move

            boolean winner= checkWinner(inputRow, inputCol, currentPlayer.playingPiece.pieceType);

            if(winner){
                this.winner = currentPlayer;
                noWinner= false;
                board.printBoard();
                return GameStatusType.WIN;
            }
        }
        return GameStatusType.DRAW;
        
    }


    public boolean checkWinner(int row, int col, PieceType pieceType){

            boolean rowMatch= true;
            boolean colMatch= true;
            boolean diagonalMatch= true;
            boolean antiDiagonalMatch= true;

            // check row
            for (int i = 0; i < board.size; i++) {
                if(board.board[row][i] == null || board.board[row][i].getPieceType() != pieceType){
                    rowMatch= false;
                    break;
                }

            }

            // check column
            for (int i = 0; i < board.size; i++) {
                if(board.board[i][col] == null || board.board[i][col].getPieceType() != pieceType){
                    colMatch= false;
                    break;
                }
            }

            // check diagonal
        
            for (int i = 0, j=0 ; i < board.size; i++, j++) {
                if(board.board[i][j] == null || board.board[i][j].getPieceType() != pieceType){
                    diagonalMatch= false;
                    break;
                }
            }
            

            // check anti diagonal
            for (int i = 0, j = board.size - 1; i < board.size; i++, j--) {
                if(board.board[i][j] == null || board.board[i][j].getPieceType() != pieceType){
                    antiDiagonalMatch= false;
                    break;
                }
            }

            return rowMatch || colMatch || diagonalMatch || antiDiagonalMatch;

        }
    
}
