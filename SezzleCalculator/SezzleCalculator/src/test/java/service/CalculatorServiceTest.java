package service;

import Sezzle_Calculator.com.example.SezzleCalculator.exception.InvalidCalculationException;
import Sezzle_Calculator.com.example.SezzleCalculator.service.CalculatorService;
import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorRequest;
import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorResponse;
import Sezzle_Calculator.com.example.SezzleCalculator.enums.Operation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import Sezzle_Calculator.com.example.SezzleCalculator.validation.CalculatorValidator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatorServiceTest {

    @Mock
    private CalculatorValidator validator;

    @InjectMocks
    private CalculatorService calculatorService;

    private CalculatorRequest request(double n1, Double n2, Operation op) {
        CalculatorRequest r = new CalculatorRequest();
        r.setNumber1(n1);
        r.setNumber2(n2);
        r.setOperation(op);
        return r;
    }

    @Test
    void testAdd() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(10, 5.0, Operation.ADD));

        assertEquals(15, res.getResult());
    }

    @Test
    void testSubtract() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(10, 5.0, Operation.SUBTRACT));

        assertEquals(5, res.getResult());
    }

    @Test
    void testMultiply() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(10, 5.0, Operation.MULTIPLY));

        assertEquals(50, res.getResult());
    }

    @Test
    void testDivide() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(10, 5.0, Operation.DIVIDE));

        assertEquals(2, res.getResult());
    }

    @Test
    void testPower() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(2, 3.0, Operation.POWER));

        assertEquals(8, res.getResult());
    }

    @Test
    void testPercentage() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(200, 10.0, Operation.PERCENTAGE));

        assertEquals(2000, res.getResult());
    }

    @Test
    void testSqrt() {
        doNothing().when(validator).validate(any());

        CalculatorResponse res =
                calculatorService.calculate(request(25, null, Operation.SQRT));

        assertEquals(5, res.getResult());
    }

    @Test
    void testNullOperationThrowsException() {
        doNothing().when(validator).validate(any());

        CalculatorRequest r = request(10, 5.0, null);

        assertThrows(
                InvalidCalculationException.class,
                () -> calculatorService.calculate(r)
        );
    }
}