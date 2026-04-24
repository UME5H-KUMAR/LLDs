import type.GameStatusType;

public class TicTacToeGame {
    public static void main(String[] args) {
        System.out.println("\n===>>> TicTacToe Game\n");
        Game game = new Game();
        game.initializeGame();

        GameStatusType status= game.startGame();

        System.err.println("\n===>>> Game Over\n");
        switch(status){
            case WIN:
                System.err.println("Congratulations " + game.winner.name + " you won the game");
                break;
            case DRAW:
                System.err.println("Game is a draw");
                break;
        }
    }
}
