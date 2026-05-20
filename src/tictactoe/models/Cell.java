package tictactoe.models;

import tictactoe.models.constants.CellState;

public class Cell {

    private int row;
    private int col;
    private CellState cellState;
    private Player player;

    public Cell(int r , int c )
    {
        this.row = r;
        this.col = c;
        this.cellState = CellState.EMPTY;
    }

    @Override
    public String toString() {
        return "Cell{" +
                "row=" + row +
                ", col=" + col +
                ", cellState=" + cellState +
                ", player=" + player +
                '}';
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public CellState getCellState() {
        return cellState;
    }

    public void setCellState(CellState cellState) {
        this.cellState = cellState;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
