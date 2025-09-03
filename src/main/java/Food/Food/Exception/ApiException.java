package Food.Food.Exception;

public class ApiException extends RuntimeException {
    public ApiException(String mesg) {
        super(mesg);
    }
}