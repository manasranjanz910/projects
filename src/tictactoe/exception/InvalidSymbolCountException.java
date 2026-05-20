package tictactoe.exception;

public class InvalidSymbolCountException extends RuntimeException{

    public InvalidSymbolCountException(String  message)
    {
        super(message);
    }
}
