import java.util.InputMismatchException;

//Custom exception class for input mismatches
public class CustomInputMismatchException extends Exception {

    // Default constructor
    public CustomInputMismatchException() {
        super("Invalid input. Please enter a valid number.");
    }

    // Constructor with custom message
    public CustomInputMismatchException(String message) {
        super(message);
    }

    // Constructor with cause (optional, useful for chaining)
    public CustomInputMismatchException(String message, Throwable cause) {
        super(message, cause);
    }
}