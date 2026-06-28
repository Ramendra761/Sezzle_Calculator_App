import axios from "axios";
import { API_URL } from "../config/api";
import {
    CalculatorRequest,
    CalculatorResponse,
} from "../types/Calculator";

export const calculate = async (
    request: CalculatorRequest
): Promise<CalculatorResponse> => {

    const response = await axios.post<CalculatorResponse>(
        API_URL,
        request
    );

    return response.data;
};