package exceptions;


// Проверяемое исключение, что путь заблокирован
public class PathBlockedException extends Exception {
    public PathBlockedException(String message) {
        super(message);
    }

    @Override public String getMessage() {
        return "Препятствие на пути: " + super.getMessage();
    }
}
