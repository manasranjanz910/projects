package tictactoe.strategy.gamewinningstrategy;

import tictactoe.models.Board;
import tictactoe.models.Move;

public interface GameWinningStrategy {
    public boolean winningStrategy(Move move , Board board);
}
