package objects;

public class RocketOperationException extends Exception {
    private final String operation;
    private final String reason;

    public RocketOperationException(String operation, String reason) {
        this.operation = operation;
        this.reason = reason;
    }

    @Override
    public String getMessage() {
        return "Операция \"" + operation + "\" невозможна: " + reason;
    }
}
