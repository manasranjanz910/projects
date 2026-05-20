package tictactoe.strategy.botplayingstrategy;

import tictactoe.models.Board;
import tictactoe.models.Move;
import tictactoe.models.Cell;

import java.util.List;


public class EasyStrategy implements BotplayingStrategy {


    @Override
    public Move makeMove(Board board) {
        for (List<Cell> cells : board.getCells())
        {
            for (Cell cell : cells)
            {
                if (cell.getCellState().equals(tictactoe.models.constants.CellState.EMPTY))
                {
                    return new Move(null,cell);
                }
            }
        }
        return null;

    }
}
