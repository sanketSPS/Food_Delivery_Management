package Food.Food.Exception;

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String mesg) {
        super(mesg);
    }
}