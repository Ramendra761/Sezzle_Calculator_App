export interface CalculatorRequest {
    number1: number;
    number2?: number;
    operation: string;
}

export interface CalculatorResponse {
    result: number;
}

export interface ErrorResponse {
    message: string;
}