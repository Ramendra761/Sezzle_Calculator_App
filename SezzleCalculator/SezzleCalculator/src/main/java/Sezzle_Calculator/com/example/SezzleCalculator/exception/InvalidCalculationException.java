package Sezzle_Calculator.com.example.SezzleCalculator.exception;

/**
 * Custom exception thrown when the calculator request is invalid.
 */
public class InvalidCalculationException extends RuntimeException {

    public InvalidCalculationException(String message) {
        super(message);
    }
}
