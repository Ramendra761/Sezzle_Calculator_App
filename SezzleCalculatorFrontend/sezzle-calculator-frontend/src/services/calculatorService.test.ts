import axios from "axios";
import { calculate } from "./calculatorService";

jest.mock("axios");

const mockedAxios = axios as jest.Mocked<typeof axios>;

describe("Calculator Service", () => {

    test("should call calculator api", async () => {

        mockedAxios.post.mockResolvedValue({

            data: {

                result: 30

            }

        });

        const response = await calculate({

            number1: 10,
            number2: 20,
            operation: "ADD"

        });

        expect(response.result).toBe(30);

    });

});