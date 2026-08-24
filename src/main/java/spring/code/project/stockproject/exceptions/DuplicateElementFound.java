package spring.code.project.stockproject.exceptions;

public class DuplicateElementFound extends RuntimeException{
    public DuplicateElementFound(String message) {
        super(message);
    }
}
