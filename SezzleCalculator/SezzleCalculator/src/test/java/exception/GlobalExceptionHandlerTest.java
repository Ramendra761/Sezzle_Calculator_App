package exception;


import Sezzle_Calculator.com.example.SezzleCalculator.dto.ErrorResponse;
import Sezzle_Calculator.com.example.SezzleCalculator.exception.GlobalExceptionHandler;
import Sezzle_Calculator.com.example.SezzleCalculator.exception.InvalidCalculationException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void shouldHandleInvalidCalculationException() {

        ResponseEntity<ErrorResponse> response =
                handler.handleInvalidCalculation(
                        new InvalidCalculationException("Division by zero"));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Division by zero",
                response.getBody().getMessage());
    }

    @Test
    void shouldHandleInvalidJsonRequest() {

        ResponseEntity<ErrorResponse> response =
                handler.handleInvalidRequest(
                        new HttpMessageNotReadableException("Invalid JSON", (HttpInputMessage) null));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Please enter valid numeric values.",
                response.getBody().getMessage());
    }

    @Test
    void shouldHandleTypeMismatch() {

        ResponseEntity<ErrorResponse> response =
                handler.handleTypeMismatch(
                        new MethodArgumentTypeMismatchException(
                                null,
                                null,
                                "",
                                null,
                                new IllegalArgumentException()));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid request parameter.",
                response.getBody().getMessage());
    }
}