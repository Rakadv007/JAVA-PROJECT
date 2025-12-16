package exceptions;

@SuppressWarnings("serial")
public class SyntaxErrorException extends RuntimeException {
    public SyntaxErrorException(String msg) {
        super(msg);
    }
}