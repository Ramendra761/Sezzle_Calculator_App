package validation;

import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorRequest;
import Sezzle_Calculator.com.example.SezzleCalculator.enums.Operation;
import Sezzle_Calculator.com.example.SezzleCalculator.exception.InvalidCalculationException;
import Sezzle_Calculator.com.example.SezzleCalculator.validation.CalculatorValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorValidatorTest {

    private final CalculatorValidator validator =
            new CalculatorValidator();

    @Test
    void shouldThrowWhenRequestIsNull() {

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(null));
    }

    @Test
    void shouldThrowWhenOperationMissing() {

        CalculatorRequest request = new CalculatorRequest();

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(request));
    }

    @Test
    void shouldThrowWhenFirstNumberMissing() {

        CalculatorRequest request = new CalculatorRequest();
        request.setOperation(Operation.ADD);

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(request));
    }

    @Test
    void shouldThrowWhenSecondNumberMissing() {

        CalculatorRequest request = new CalculatorRequest();
        request.setNumber1(10.0);
        request.setOperation(Operation.ADD);

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(request));
    }

    @Test
    void shouldThrowWhenDivideByZero() {

        CalculatorRequest request = new CalculatorRequest();
        request.setNumber1(10.0);
        request.setNumber2(0.0);
        request.setOperation(Operation.DIVIDE);

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(request));
    }

    @Test
    void shouldThrowForNegativeSquareRoot() {

        CalculatorRequest request = new CalculatorRequest();
        request.setNumber1(-25.0);
        request.setOperation(Operation.SQRT);

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(request));
    }

    @Test
    void shouldThrowWhenSquareRootHasSecondNumber() {

        CalculatorRequest request = new CalculatorRequest();
        request.setNumber1(25.0);
        request.setNumber2(10.0);
        request.setOperation(Operation.SQRT);

        assertThrows(
                InvalidCalculationException.class,
                () -> validator.validate(request));
    }

    @Test
    void shouldPassForValidRequest() {

        CalculatorRequest request = new CalculatorRequest();
        request.setNumber1(20.0);
        request.setNumber2(10.0);
        request.setOperation(Operation.ADD);

        assertDoesNotThrow(() -> validator.validate(request));
    }
}