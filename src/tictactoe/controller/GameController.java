package tictactoe.controller;

import tictactoe.models.Game;
import tictactoe.models.constants.GameState;
import tictactoe.models.Player;

import java.util.List;

public class GameController {


    public Game startGame(int dimension, List<Player> players)
    {
        return Game.getbuilder().setDimension(dimension).setPlayers(players).build();

    }

    public void displayBoard(Game game)
    {
        game.displayBoard();
    }
    public void makeMove(Game game)
    {
        game.makeMove();
    }
    public GameState getGameState(Game game)
    {
        return game.getGameState();
    }



}
