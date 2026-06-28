package Sezzle_Calculator.com.example.SezzleCalculator.service;

import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorRequest;
import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorResponse;
import Sezzle_Calculator.com.example.SezzleCalculator.exception.InvalidCalculationException;
import org.springframework.beans.factory.annotation.Autowired;
import Sezzle_Calculator.com.example.SezzleCalculator.validation.CalculatorValidator;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    @Autowired
    private CalculatorValidator validator;



    /**
     * Validates the request and performs the requested calculation.
     */
    public CalculatorResponse calculate(CalculatorRequest request) {

        validator.validate(request);

        if (request.getOperation() == null) {
            throw new InvalidCalculationException("Operation cannot be null");
        }

        double result;

        switch (request.getOperation()) {

            case ADD:
                result = request.getNumber1() + request.getNumber2();
                break;

            case SUBTRACT:
                result = request.getNumber1() - request.getNumber2();
                break;

            case MULTIPLY:
                result = request.getNumber1() * request.getNumber2();
                break;

            case DIVIDE:
                result = request.getNumber1() / request.getNumber2();
                break;

            case POWER:
                result = Math.pow(request.getNumber1(), request.getNumber2());
                break;

            case PERCENTAGE:
                result = (request.getNumber1() / request.getNumber2()) * 100;
                break;

            case SQRT:
                result = Math.sqrt(request.getNumber1());
                break;

            default:
                throw new InvalidCalculationException("Unsupported operation.");
        }

        return new CalculatorResponse(result);
    }
}
