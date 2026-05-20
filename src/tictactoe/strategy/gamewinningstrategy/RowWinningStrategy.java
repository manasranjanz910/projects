package tictactoe.strategy.gamewinningstrategy;

import tictactoe.models.Board;
import tictactoe.models.Move;

import java.util.HashMap;
import java.util.Map;

public class RowWinningStrategy implements GameWinningStrategy{
    Map<Integer, Map<Character,Integer>> rowCount = new HashMap<>();
    @Override
    public boolean winningStrategy(Move move, Board board) {
        int row = move.getCell().getRow();
        char symbol = move.getPlayer().getSymbol().getSchar();
        if (!rowCount.containsKey(row))
        {
            rowCount.put(row,new HashMap<>());
        }
        Map<Character,Integer> symbolCount = rowCount.get(row);
        if (!symbolCount.containsKey(symbol))
        {
            symbolCount.put(symbol,1);
        }
        else
        {
            symbolCount.put(symbol, symbolCount.get(symbol)+1);
        }

        if (symbolCount.get(symbol) == board.getSize())
        {
            return true;
        }

    return false;

    }
}
