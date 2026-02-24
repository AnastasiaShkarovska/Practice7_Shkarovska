package task3;

public class ReceiptGenerationExeption extends RuntimeException {

    public ReceiptGenerationExeption(String message, Throwable cause) {
        super(message, cause);
    }
}