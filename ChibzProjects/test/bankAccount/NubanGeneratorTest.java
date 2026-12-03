package bankAccount;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("NubanGenerator")
public class NubanGeneratorTest {

    // -----------------------------------------------------------------------
    // computeCheckDigit — CBN document examples
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Example 1: First Bank (011) serial 000001457 → check digit 9")
    public void checkDigitExample1() {
        // from the CBN NUBAN document:
        // 0*3+1*7+1*3+0*3+0*7+0*3+0*3+0*7+1*3+4*3+5*7+7*3 = 81
        // 81 % 10 = 1  →  10 - 1 = 9
        int checkDigit = NubanGenerator.computeCheckDigit("011", "000001457");
        assertEquals(9, checkDigit);
    }

    @Test
    @DisplayName("Example 2: First Bank (011) serial 000000022 → check digit 0")
    public void checkDigitExample2() {
        // from the CBN NUBAN document:
        // 0*3+1*7+1*3+0*3+0*7+0*3+0*3+0*7+0*3+0*3+2*7+2*3 = 30
        // 30 % 10 = 0  →  10 - 0 = 10  →  use 0
        int checkDigit = NubanGenerator.computeCheckDigit("011", "000000022");
        assertEquals(0, checkDigit);
    }

    // -----------------------------------------------------------------------
    // generateAccountNumber
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Example 1: generated account number is 0000014579")
    public void generateAccountNumberExample1() {
        String accountNumber = NubanGenerator.generateAccountNumber("011", "000001457");
        assertEquals("0000014579", accountNumber);
    }

    @Test
    @DisplayName("Example 2: generated account number is 0000000220")
    public void generateAccountNumberExample2() {
        String accountNumber = NubanGenerator.generateAccountNumber("011", "000000022");
        assertEquals("0000000220", accountNumber);
    }

    @Test
    @DisplayName("generated account number is always 10 digits")
    public void generatedAccountNumberIsAlwaysTenDigits() {
        String accountNumber = NubanGenerator.generateAccountNumber("044", "000000001");
        assertEquals(10, accountNumber.length());
    }

    // -----------------------------------------------------------------------
    // isValid
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("isValid returns true for a correct NUBAN (example 1)")
    public void isValidReturnsTrueForCorrectNuban() {
        assertTrue(NubanGenerator.isValid("011", "0000014579"));
    }

    @Test
    @DisplayName("isValid returns true for a correct NUBAN (example 2)")
    public void isValidReturnsTrueForCorrectNubanExample2() {
        assertTrue(NubanGenerator.isValid("011", "0000000220"));
    }

    @Test
    @DisplayName("isValid returns false when the check digit is wrong")
    public void isValidReturnsFalseForWrongCheckDigit() {
        // last digit changed from 9 to 5
        assertFalse(NubanGenerator.isValid("011", "0000014575"));
    }

    @Test
    @DisplayName("isValid returns false for a null account number")
    public void isValidReturnsFalseForNull() {
        assertFalse(NubanGenerator.isValid("011", null));
    }

    @Test
    @DisplayName("isValid returns false when account number is not 10 digits")
    public void isValidReturnsFalseForWrongLength() {
        assertFalse(NubanGenerator.isValid("011", "12345"));
    }

    // -----------------------------------------------------------------------
    // formatSerial
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("formatSerial pads 1 to 000000001")
    public void formatSerialPadsToNineDigits() {
        assertEquals("000000001", NubanGenerator.formatSerial(1));
    }

    @Test
    @DisplayName("formatSerial does not pad a 9-digit number")
    public void formatSerialDoesNotPadNineDigitNumber() {
        assertEquals("123456789", NubanGenerator.formatSerial(123456789));
    }

    @Test
    @DisplayName("formatSerial throws for serial <= 0")
    public void formatSerialThrowsForZero() {
        assertThrows(IllegalArgumentException.class, () -> NubanGenerator.formatSerial(0));
    }

    @Test
    @DisplayName("formatSerial throws for serial > 999999999")
    public void formatSerialThrowsForOverflow() {
        assertThrows(IllegalArgumentException.class, () -> NubanGenerator.formatSerial(1_000_000_000));
    }

    // -----------------------------------------------------------------------
    // Input validation
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("computeCheckDigit throws when bank code is null")
    public void throwsForNullBankCode() {
        assertThrows(IllegalArgumentException.class,
                () -> NubanGenerator.computeCheckDigit(null, "000001457"));
    }

    @Test
    @DisplayName("computeCheckDigit throws when bank code is not 3 digits")
    public void throwsForShortBankCode() {
        assertThrows(IllegalArgumentException.class,
                () -> NubanGenerator.computeCheckDigit("01", "000001457"));
    }

    @Test
    @DisplayName("computeCheckDigit throws when serial number is null")
    public void throwsForNullSerial() {
        assertThrows(IllegalArgumentException.class,
                () -> NubanGenerator.computeCheckDigit("011", null));
    }

    @Test
    @DisplayName("computeCheckDigit throws when serial number is not 9 digits")
    public void throwsForShortSerial() {
        assertThrows(IllegalArgumentException.class,
                () -> NubanGenerator.computeCheckDigit("011", "00001457"));
    }

    // -----------------------------------------------------------------------
    // Bank integration — account numbers produced by Bank are valid NUBANs
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("account numbers generated by Bank pass NUBAN validation")
    public void bankProducesValidNubanAccountNumbers() {
        Bank firstBank = new Bank("First Bank", "011");
        Account account = firstBank.registerCustomer("Ada", "Obi", "1234");

        assertTrue(NubanGenerator.isValid("011", account.getNumber()));
    }

    @Test
    @DisplayName("each account registered in a bank gets a unique NUBAN")
    public void eachAccountGetsUniqueNuban() {
        Bank gtb = new Bank("GTBank", "058");
        Account a1 = gtb.registerCustomer("Emeka", "Eze", "1111");
        Account a2 = gtb.registerCustomer("Ngozi", "Obi", "2222");
        Account a3 = gtb.registerCustomer("Tunde", "Bello", "3333");

        assertNotEquals(a1.getNumber(), a2.getNumber());
        assertNotEquals(a2.getNumber(), a3.getNumber());
    }

    @Test
    @DisplayName("Bank constructor rejects a bank code that is not 3 digits")
    public void bankConstructorRejectsInvalidBankCode() {
        assertThrows(IllegalArgumentException.class, () -> new Bank("BadBank", "11"));
    }
}
