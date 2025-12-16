package exceptions;

@SuppressWarnings("serial")
public class DivideByZeroException extends RuntimeException {
    public DivideByZeroException() {
        super("Division by zero");
    }
}