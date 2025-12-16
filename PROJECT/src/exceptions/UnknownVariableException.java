package exceptions;

@SuppressWarnings("serial")
public class UnknownVariableException extends RuntimeException {
    public UnknownVariableException(String var) {
        super("Unknown variable: " + var);
    }
}