package tictactoe.strategy.gamewinningstrategy;

import tictactoe.models.Board;
import tictactoe.models.Move;

import java.util.HashMap;
import java.util.Map;

public class DiagonalWinningStrategy implements GameWinningStrategy{

    Map<Character,Integer> leftDiagonalCount = new HashMap<>();
    Map<Character,Integer> rightDiagonalCount = new HashMap<>();
    @Override
    public boolean winningStrategy(Move move, Board board) {

            int row = move.getCell().getRow();
            int col = move.getCell().getCol();
            char symbol = move.getPlayer().getSymbol().getSchar();
            if (row == col)
            {
                if (leftDiagonalCount.containsKey(symbol))
                {
                    leftDiagonalCount.put(symbol, leftDiagonalCount.get(symbol)+1);
                }
                else
                {
                    leftDiagonalCount.put(symbol,1);
                }
                if (leftDiagonalCount.get(symbol) == board.getSize())
                {
                    return true;
                }
            }
            if (row+col == board.getSize()-1)
            {
                if (rightDiagonalCount.containsKey(symbol))
                {
                    rightDiagonalCount.put(symbol, rightDiagonalCount.get(symbol)+1);
                }
                else
                {
                    rightDiagonalCount.put(symbol,1);
                }
                if (rightDiagonalCount.get(symbol) == board.getSize())
                {
                    return true;
                }
            }
            return false;

    }
}
