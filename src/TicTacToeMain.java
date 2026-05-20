import tictactoe.controller.GameController;
import tictactoe.models.*;
import tictactoe.models.constants.BotDifficultyLevel;
import tictactoe.models.constants.GameState;
import tictactoe.models.constants.Playertype;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TicTacToeMain {
   public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        GameController gameController = new GameController();
        Player p1   = new Player(1,"Manas", Playertype.HUMAN,new Symbol('0'));
        Bot bot = new Bot(2,"Bot", Playertype.BOT,new Symbol('X'), BotDifficultyLevel.EASY);
        List<Player> players =   new ArrayList<>();
        players.add(p1);
        players.add(bot);
        Game game =   gameController.startGame(3,players);
        while (gameController.getGameState(game).equals(GameState.INPROGRESS))
        {
             gameController.displayBoard(game);
             gameController.makeMove(game);
        }
        if (gameController.getGameState(game).equals(GameState.DRAW))
        {
            System.out.println("Game is draw");
            gameController.displayBoard(game);
        }
        else
        {
            System.out.println("Winner is " + game.getWinner().getName());
            gameController.displayBoard(game);
        }


    }
}
