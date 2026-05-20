package tictactoe.models;

import tictactoe.models.constants.CellState;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int size;
    private  List<List<Cell>> cells;

    public Board(int dimention)
    {
        this.size = dimention;
        cells = new ArrayList<>();

        for (int i=0;i<size;i++)
        {
            cells.add(new ArrayList<>());
            for (int j=0;j<size;j++)
            {
                cells.get(i).add(new Cell(i,j));
            }
        }
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<List<Cell>> getCells() {
        return cells;
    }

    public void setCells(List<List<Cell>> cells) {
        this.cells = cells;
    }

    public void printBoard() {
       for (List<Cell> cellList : cells)
       {
           for (int i=0;i<cellList.size();i++)
           {
               if (cellList.get(i).getCellState() == CellState.EMPTY)
               {
                   System.out.print("|  |");
               }
               else
               {
                  System.out.print("| " + cellList.get(i).getPlayer().getSymbol().getSchar() + " |");
               }

           }
           System.out.println();
       }
    }
}
