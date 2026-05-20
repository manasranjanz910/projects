package tictactoe.strategy.botplayingstrategy;
import tictactoe.models.Board;
import tictactoe.models.Move;
public interface BotplayingStrategy {

    Move makeMove(Board board);
}
