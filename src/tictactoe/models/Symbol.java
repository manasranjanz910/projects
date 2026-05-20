package tictactoe.models;

public class Symbol {
    private char schar;

        public Symbol(char schar) {
            this.schar = schar;
        }

    public char getSchar() {
        return schar;
    }

    public void setSchar(char schar) {
        this.schar = schar;
    }

    @Override
    public String toString() {
        return "Symbol{" +
                "schar=" + schar +
                '}';
    }
}
