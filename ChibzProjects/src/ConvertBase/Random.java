package ConvertBase;

public class Random {

    public static int convert(int number, int currentBase, int convertedBase) {
        if (currentBase < 2 || currentBase > 10 || convertedBase < 2 || convertedBase > 10) {
            throw new IllegalArgumentException("Bases must be between 2 and 10");
        }
        int baseTen = convertToBaseTen(number, currentBase);
        return convertFromBaseTen(baseTen, convertedBase);
    }

    // Helper 1: Positional Expansion (Math Method)
    private static int convertToBaseTen(int number, int base) {
        int baseTenValue = 0;
        int multiplier = 1; // Represents base^0, then base^1, base^2, etc.

        while (number > 0) {
            int digit = number % 10;     // Extract the last digit on the right
            baseTenValue += digit * multiplier; // Multiply digit by its place value
            multiplier *= base;          // Increase the place value power (e.g., 1, 4, 16...)
            number /= 10;                // Remove the last digit from the number
        }
        return baseTenValue;
    }

    // Helper 2: Successive Division (Math Method)
    private static int convertFromBaseTen(int baseTenNumber, int targetBase) {
        if (baseTenNumber == 0) return 0;

        int result = 0;
        int placeValue = 1; // Helps build the new number from right to left

        while (baseTenNumber > 0) {
            int remainder = baseTenNumber % targetBase; // Get the remainder
            result += remainder * placeValue;          // Place the remainder in the correct column
            placeValue *= 10;                          // Move to the next decimal column (ones, tens, hundreds)
            baseTenNumber /= targetBase;               // Divide the number for the next loop
        }
        return result;
    }
}
