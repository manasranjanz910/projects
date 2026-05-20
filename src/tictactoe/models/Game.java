package tictactoe.models;

import tictactoe.exception.InvalidDimentionException;
import tictactoe.exception.InvalidPlayerCountException;
import tictactoe.exception.InvalidSymbolCountException;
import tictactoe.models.constants.CellState;
import tictactoe.models.constants.GameState;
import tictactoe.models.constants.Playertype;
import tictactoe.strategy.gamewinningstrategy.ColumnWinningStrategy;
import tictactoe.strategy.gamewinningstrategy.DiagonalWinningStrategy;
import tictactoe.strategy.gamewinningstrategy.GameWinningStrategy;
import tictactoe.strategy.gamewinningstrategy.RowWinningStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {
    private Board board;
    private Player winner;
    private List<Player> players;
    private List<Move> moves;
    private GameState gameState;
    private int nextPlayerIndex;
    private List<GameWinningStrategy> gameWinningStrategies;

    private Game (int dimension , List<Player> players,List<GameWinningStrategy> winningStrategies)
    {
        this.board = new Board(dimension);
        this.players = players;
        this.gameState = GameState.INPROGRESS;
        this.moves = new ArrayList<>();
        this.nextPlayerIndex = 0;
        this.gameWinningStrategies = winningStrategies;
    }

    public List<GameWinningStrategy> getGameWinningStrategies() {
        return gameWinningStrategies;
    }

    public void setGameWinningStrategies(List<GameWinningStrategy> gameWinningStrategies) {
        this.gameWinningStrategies = gameWinningStrategies;
    }

    public static Builder getbuilder()
    {
        return new Builder();
    }
    public void displayBoard()
    {
        board.printBoard();
    }




    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public boolean checkCellState(Move move , Board board)
    {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        // check bounds first
        if (row < 0 || row >= board.getSize() || col < 0 || col >= board.getSize()) {
            return false;
        }
        Cell cell = board.getCells().get(row).get(col);
        return cell.getCellState() == CellState.EMPTY;



    }
    public boolean winningstrategy(Move move , Board board)
    {
            for (GameWinningStrategy gameWinningStrategy : gameWinningStrategies)
            {
                if (gameWinningStrategy.winningStrategy(move,board))
                {
                    return true;
                }

            }
            return false;
    }

    public void makeMove() {

            Player currentPlayer = players.get(nextPlayerIndex);
            System.out.println(currentPlayer.getName()+"'s move");
            Move move = currentPlayer.makeMove(board);
            //validation
            if (!checkCellState(move,board))
            {
                System.out.println("Invalid move,please try again...");
                return;
            }
            //place the move on the board
            int row = move.getCell().getRow();
            int col = move.getCell().getCol();
            Cell cell = board.getCells().get(row).get(col);
            cell.setPlayer(currentPlayer);
            cell.setCellState(CellState.FILLED);
            Move finalMove = new Move(currentPlayer,cell);
            // As soon as the move made store it in the list
            moves.add(move);
            // After every move check if the move is winning move or not and also check for draw
            if (winningstrategy(finalMove , board))
            {
                gameState = GameState.END;
                winner = currentPlayer;
                return;
            }
            if (moves.size() == board.getSize()*board.getSize())
            {
                gameState = GameState.DRAW;
                return;
            }
        nextPlayerIndex+=1;
        nextPlayerIndex %= players.size();

    }



    public static class Builder
    {
        int dimension;
        List<Player>players;

        public int getDimension() {
            return dimension;
        }

        public Builder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public List<Player> getPlayers() {
            return players;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        private void validatePlayerCount()
        {
            if (players.size() != dimension-1)
            {
                throw new InvalidPlayerCountException("Invalid player count, player count should be "+(dimension-1));
            }
        }
        private void validateSymbol()
        {
            Map<Character,Integer>  symbolCount = new HashMap<>();
            for (Player player : players)
            {
                if (symbolCount.containsKey(player.getSymbol().getSchar()))
                {
                    symbolCount.put(player.getSymbol().getSchar(),symbolCount.get(player.getSymbol().getSchar())+1);
                }
                else {
                    symbolCount.put(player.getSymbol().getSchar(), 1);
                }
                for (char c : symbolCount.keySet())
                {

                    if (symbolCount.get(c)>1)
                    {
                        throw new InvalidSymbolCountException("Invalid symbol count, symbol "+c+" is used by more than 1 player");
                    }
                }

            }
        }
       private void validateBotCount()
       {
           int botCount = 0;
           for (Player player : players)
           {
               if (player.getPlayerType().equals(Playertype.BOT))
               {
                   botCount++;
               }
           }
           if (botCount > 1)
           {
               throw new InvalidPlayerCountException("Invalid bot count, bot count should be less than or equal to 1");
           }
       }
       private void validateDimention()
       {
           try {
               if (dimension < 3) {
                   throw new InvalidDimentionException("Invalid dimension, dimension shouldn't be less than 3");
               }
           }
           catch (InvalidDimentionException e)
           {
               System.out.println(e.getMessage());
               throw e;
           }
           try {
               if (dimension > 3) {
                   throw new InvalidDimentionException("Invalid dimension, dimension shouldn't be greater than 3");
               }
           }
           catch (InvalidDimentionException e)
           {
               System.out.println(e.getMessage());
               throw e;
           }

       }




        private void validateGame(int dimention , List<Player> players)
        {
            validateDimention();
            validatePlayerCount();
            validateSymbol();
            validateBotCount();


        }

        public Game build()
        {
            //
            validateGame(dimension,players);
            return new Game(dimension,players,List.of(new RowWinningStrategy(),new ColumnWinningStrategy(),new DiagonalWinningStrategy()));

        }


    }
}
