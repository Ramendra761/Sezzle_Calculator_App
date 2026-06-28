package Sezzle_Calculator.com.example.SezzleCalculator.validation;

import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorRequest;
import Sezzle_Calculator.com.example.SezzleCalculator.enums.Operation;
import Sezzle_Calculator.com.example.SezzleCalculator.exception.InvalidCalculationException;
import org.springframework.stereotype.Component;

/**
 * Validates calculator requests before any calculation is performed.
 */
@Component
public class CalculatorValidator {

    public void validate(CalculatorRequest request) {

        if (request == null) {
            throw new InvalidCalculationException("Request cannot be null.");
        }

        if (request.getOperation() == null) {
            throw new InvalidCalculationException("Operation is required.");
        }

        if (request.getNumber1() == null) {
            throw new InvalidCalculationException("First number is required.");
        }

        // Square Root uses only one number.
        if (request.getOperation() == Operation.SQRT) {

            if (request.getNumber2() != null) {
                throw new InvalidCalculationException(
                        "Square Root accepts only one number.");
            }

            if (request.getNumber1() < 0) {
                throw new InvalidCalculationException(
                        "Cannot calculate square root of a negative number.");
            }

            return;
        }

        // Remaining operations require two numbers.
        if (request.getNumber2() == null) {
            throw new InvalidCalculationException(
                    "Second number is required.");
        }

        if (request.getOperation() == Operation.DIVIDE
                && request.getNumber2() == 0) {

            throw new InvalidCalculationException(
                    "Division by zero is not allowed.");
        }
    }
}
