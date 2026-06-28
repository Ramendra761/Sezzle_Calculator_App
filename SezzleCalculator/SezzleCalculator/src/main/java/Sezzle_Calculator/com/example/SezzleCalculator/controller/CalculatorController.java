package Sezzle_Calculator.com.example.SezzleCalculator.controller;

import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorRequest;
import Sezzle_Calculator.com.example.SezzleCalculator.dto.CalculatorResponse;
import org.springframework.beans.factory.annotation.Autowired;
import Sezzle_Calculator.com.example.SezzleCalculator.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController


///* Enable for the CORS so the React frontend (localhost:3000)
//can connect with this backend during development and deployment.
//*/
@CrossOrigin(origins = "*")
public class CalculatorController {


    //for automatic dependency injection in java we use @Autowired
    @Autowired
    private CalculatorService calculatorService;


    @PostMapping("/api/calculator")
    public ResponseEntity<CalculatorResponse> calculate(
            @RequestBody CalculatorRequest request) {

        CalculatorResponse response =
                calculatorService.calculate(request);

        return ResponseEntity.ok(response);
    }
}