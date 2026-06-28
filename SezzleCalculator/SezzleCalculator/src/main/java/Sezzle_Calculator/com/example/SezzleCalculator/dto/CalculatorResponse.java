package Sezzle_Calculator.com.example.SezzleCalculator.dto;


public class CalculatorResponse {

    private Double result;

    public CalculatorResponse() {
    }

    public CalculatorResponse(Double result) {
        this.result = result;
    }

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }
}
