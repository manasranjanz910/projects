package tictactoe.models;

import tictactoe.models.constants.Playertype;

import java.util.Scanner;

public class Player {

    private int id;
    private String name;
    private Playertype playerType;
    private Symbol symbol;
    Scanner sc ;

    public Player(int id, String name, Playertype playerType, Symbol symbol) {
        this.id = id;
        this.name = name;
        this.playerType = playerType;
        this.symbol = symbol;
        sc = new Scanner(System.in);
    }



    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", playerType=" + playerType +
                ", symbol=" + symbol +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Playertype getPlayerType() {
        return playerType;
    }

    public void setPlayerType(Playertype playerType) {
        this.playerType = playerType;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(
            Symbol symbol) {

        this.symbol = symbol;
    }

    public Move makeMove(Board board) {

        System.out.println("Enter the row for your move");
        int row = sc.nextInt();
        System.out.println("Enter the column for your move");
        int col = sc.nextInt();
        Cell cell = new Cell(row, col);
        Move move = new Move(this, cell);
        return move;

    }
}
