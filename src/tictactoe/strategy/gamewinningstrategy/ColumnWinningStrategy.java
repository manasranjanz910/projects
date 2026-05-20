package tictactoe.strategy.gamewinningstrategy;

import tictactoe.models.Board;
import tictactoe.models.Move;

import java.util.HashMap;
import java.util.Map;

public class ColumnWinningStrategy implements GameWinningStrategy{
    Map<Integer, Map<Character,Integer>>columnCount = new HashMap<>();
    @Override
    public boolean winningStrategy(Move move, Board board) {
        int col = move.getCell().getCol();
        char symbol = move.getPlayer().getSymbol().getSchar();
        if (!columnCount.containsKey(col))
        {
            columnCount.put(col,new HashMap<>());
        }
        Map<Character,Integer> symbolCount = columnCount.get(col);
        if (!symbolCount.containsKey(symbol))
        {
            symbolCount.put(symbol,1);
        }
        else
        {
            symbolCount.put(symbol, symbolCount.get(symbol)+1);
        }

        for (char s : symbolCount.keySet())
        {
            if (symbolCount.get(s) == board.getSize())
            {
                return true;
            }
        }

        return false;


    }
}
