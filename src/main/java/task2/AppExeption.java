package task2;

class AppException extends RuntimeException { // Unchecked base
    public AppException(String message, Throwable cause) { super(message, cause); }
}