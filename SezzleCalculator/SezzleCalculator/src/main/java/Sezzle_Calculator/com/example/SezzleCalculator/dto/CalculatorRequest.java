package Sezzle_Calculator.com.example.SezzleCalculator.dto;

import Sezzle_Calculator.com.example.SezzleCalculator.enums.Operation;

/*
We intentionally did not use Lombok.
Reason:
Easy to explain.
*/

public class CalculatorRequest {

    private Double number1;

    private Double number2;

    private Operation operation;

    public CalculatorRequest() {
    }

    public Double getNumber1() {
        return number1;
    }

    public void setNumber1(Double number1) {
        this.number1 = number1;
    }

    public Double getNumber2() {
        return number2;
    }

    public void setNumber2(Double number2) {
        this.number2 = number2;
    }

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }
}