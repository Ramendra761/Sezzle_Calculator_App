import React, { useState } from "react";
import "./Calculator.css";
import { calculate } from "../services/calculatorService";

function Calculator() {

    // Stores first number entered by the user
    const [number1, setNumber1] = useState("");

    // Stores second number (not required for Square Root)
    const [number2, setNumber2] = useState("");

    // Stores selected operation
    const [operation, setOperation] = useState("ADD");

    // Stores calculated result
    const [result, setResult] = useState("");

    // Stores error message from backend
    const [error, setError] = useState("");

    // Displays loading text while API is executing
    const [loading, setLoading] = useState(false);

    /**
     * Returns true if selected operation is Square Root.
     * Used to hide second input field.
     */
    const isSquareRoot = operation === "SQRT";

    /**
     * Calls backend API and displays result.
     */
    const calculateResult = async () => {

        setError("");
        setResult("");

        // First number is mandatory
        if (number1.trim() === "") {
            setError("Please enter first number.");
            return;
        }

        // Second number required except for SQRT
        if (!isSquareRoot && number2.trim() === "") {
            setError("Please enter second number.");
            return;
        }

        try {

            setLoading(true);

            const response = await calculate({

                number1: Number(number1),

                number2: isSquareRoot
                    ? undefined
                    : Number(number2),

                operation: operation

            });

            setResult(response.result.toString());

        } catch (err: any) {

            if (err.response?.data?.message) {

                setError(err.response.data.message);

            } else {

                setError("Something went wrong.");

            }

        } finally {

            setLoading(false);

        }

    };

    return (

        <div className="calculator">

            <h2>Calculator</h2>

            <label>First Number</label>

            <input
                type="number"
                value={number1}
                onChange={(e) => setNumber1(e.target.value)}
                placeholder="Enter first number"
            />

            {!isSquareRoot && (

                <>

                    <label>Second Number</label>

                    <input
                        type="number"
                        value={number2}
                        onChange={(e) => setNumber2(e.target.value)}
                        placeholder="Enter second number"
                    />

                </>

            )}

            <label>Select Operation</label>

            <div className="button-container">

                <button
                    className={operation === "ADD" ? "selected" : ""}
                    onClick={() => setOperation("ADD")}
                >
                    +
                </button>

                <button
                    className={operation === "SUBTRACT" ? "selected" : ""}
                    onClick={() => setOperation("SUBTRACT")}
                >
                    -
                </button>

                <button
                    className={operation === "MULTIPLY" ? "selected" : ""}
                    onClick={() => setOperation("MULTIPLY")}
                >
                    ×
                </button>

                <button
                    className={operation === "DIVIDE" ? "selected" : ""}
                    onClick={() => setOperation("DIVIDE")}
                >
                    ÷
                </button>

                <button
                    className={operation === "POWER" ? "selected" : ""}
                    onClick={() => setOperation("POWER")}
                >
                    xʸ
                </button>

                <button
                    className={operation === "PERCENTAGE" ? "selected" : ""}
                    onClick={() => setOperation("PERCENTAGE")}
                >
                    %
                </button>

                <button
                    className={operation === "SQRT" ? "selected" : ""}
                    onClick={() => setOperation("SQRT")}
                >
                    √
                </button>

            </div>

            <button
                className="calculate-button"
                onClick={calculateResult}
                disabled={loading}
            >
                {loading ? "Calculating..." : "="}
            </button>

            {result && (

                <div className="result">

                    Result : {result}

                </div>

            )}

            {error && (

                <div className="error">

                    {error}

                </div>

            )}

        </div>

    );

}

export default Calculator;