package bankAccount;

public class NubanGenerator {

    private static final int[] WEIGHTS = {3, 7, 3, 3, 7, 3, 3, 7, 3, 3, 7, 3};

    public static int computeCheckDigit(String bankCode, String serialNumber) {
        if (bankCode == null || bankCode.length() != 3) {
            throw new IllegalArgumentException("Bank code must be exactly 3 digits");
        }
        if (serialNumber == null || serialNumber.length() != 9) {
            throw new IllegalArgumentException("Serial number must be exactly 9 digits");
        }

        String combined = bankCode + serialNumber;

        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(combined.charAt(i));
            if (digit < 0 || digit > 9) {
                throw new IllegalArgumentException("Bank code and serial number must contain only digits");
            }
            sum += digit * WEIGHTS[i];
        }

        int remainder = sum % 10;
        int checkDigit = 10 - remainder;
        return checkDigit == 10 ? 0 : checkDigit;
    }

    public static String generateAccountNumber(String bankCode, String serialNumber) {
        int checkDigit = computeCheckDigit(bankCode, serialNumber);
        return serialNumber + checkDigit;
    }

    public static boolean isValid(String bankCode, String accountNumber) {
        if (accountNumber == null || accountNumber.length() != 10) {
            return false;
        }
        String serialNumber = accountNumber.substring(0, 9);
        int expectedCheckDigit = computeCheckDigit(bankCode, serialNumber);
        int actualCheckDigit = Character.getNumericValue(accountNumber.charAt(9));
        return expectedCheckDigit == actualCheckDigit;
    }

    public static String formatSerial(int serial) {
        if (serial <= 0 || serial > 999_999_999) {
            throw new IllegalArgumentException("Serial must be between 1 and 999999999");
        }
        return String.format("%09d", serial);
    }
}
