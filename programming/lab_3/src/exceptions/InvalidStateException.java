package exceptions;

// Непроверяемое исключение, если герой идет куда-то, еще не проснувшись или не спустившись с дерева
public class InvalidStateException extends RuntimeException {
    public InvalidStateException(String message) {
        super(message);
    }

    @Override public String getMessage() {
        return "Некорректное состояние персонажа: " + super.getMessage();
    }
}
