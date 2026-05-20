package tictactoe.factory;

import tictactoe.strategy.botplayingstrategy.BotplayingStrategy;
import tictactoe.models.constants.BotDifficultyLevel;
import tictactoe.strategy.botplayingstrategy.EasyStrategy;
import tictactoe.strategy.botplayingstrategy.HardStrategy;
import tictactoe.strategy.botplayingstrategy.MediumStrategy;

public class BotPlayingFactory {

    public static BotplayingStrategy getBotPlayingstrategy(BotDifficultyLevel botDifficultyLevel)
    {
        if (botDifficultyLevel.equals(BotDifficultyLevel.EASY))
        {
            return new EasyStrategy();
        }
        else if (botDifficultyLevel.equals(BotDifficultyLevel.MEDIUM))
        {
            return new MediumStrategy();
        }
        else if (botDifficultyLevel.equals(BotDifficultyLevel.HARD))
        {
             return new HardStrategy();
        }
        else
        {
            return null;
        }
    }
}
