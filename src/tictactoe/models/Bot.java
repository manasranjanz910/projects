package tictactoe.models;

import tictactoe.factory.BotPlayingFactory;
import tictactoe.models.constants.BotDifficultyLevel;
import tictactoe.models.constants.Playertype;
import tictactoe.strategy.botplayingstrategy.BotplayingStrategy;

public class Bot extends Player {
    private BotDifficultyLevel botDifficultyLevel;
    private BotplayingStrategy botplayingStrategy;


    public BotDifficultyLevel getBotDifficultyLevel() {
        return botDifficultyLevel;
    }

    public void setBotDifficultyLevel(BotDifficultyLevel botDifficultyLevel) {
        this.botDifficultyLevel = botDifficultyLevel;
    }

    public Bot(int id, String name, Playertype playerType, Symbol symbol, BotDifficultyLevel botDifficultyLevel) {
        super(id, name, Playertype.BOT, symbol);
        this.botDifficultyLevel = botDifficultyLevel;
        this.botplayingStrategy = BotPlayingFactory.getBotPlayingstrategy(botDifficultyLevel);
    }

    @Override
    public String toString() {
        return "Bot{" +
                "botDifficultyLevel=" + botDifficultyLevel +
                '}';
    }

    @Override
    public Move makeMove(Board board)
    {

        Move move = botplayingStrategy.makeMove(board);
        move.setPlayer(this);
        return move;
    }




}
