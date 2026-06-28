import { render, screen } from "@testing-library/react";
import Calculator from "./Calculator";

describe("Calculator Component", () => {

    test("renders heading", () => {

        render(<Calculator />);

        expect(
            screen.getByText("Calculator")
        ).toBeInTheDocument();

    });

    test("renders first input", () => {

        render(<Calculator />);

        expect(
            screen.getByPlaceholderText(
                "Enter first number"
            )
        ).toBeInTheDocument();

    });

    test("renders second input", () => {

        render(<Calculator />);

        expect(
            screen.getByPlaceholderText(
                "Enter second number"
            )
        ).toBeInTheDocument();

    });

    test("renders calculate button", () => {

        render(<Calculator />);

        expect(
            screen.getByText("=")
        ).toBeInTheDocument();

    });

});