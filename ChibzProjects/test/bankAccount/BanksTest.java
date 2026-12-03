package bankAccount;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BanksTest {

    private CentralBank banks;
    private Bank chibz;
    private Bank second;
    private String chibzAccount;
    private String secondAccount;

    @BeforeEach
    public void setUp() {
        banks = new CentralBank();
        chibz = new Bank("ChibzBank", "100");
        second = new Bank("SecondBank", "057");
        banks.addBank(chibz);
        banks.addBank(second);
        Account chi = chibz.registerCustomer("Ryan", "Ariyo", "1234");
        chibzAccount = chi.getNumber();
        chibz.deposit(chibzAccount, 1000.0);
        Account me = second.registerCustomer("Quadri", "Ariyo", "5678");
        secondAccount = me.getNumber();
    }

    @Test
    public void addedBankCanBeFoundByName() {
        assertNotNull(banks.findBank("ChibzBank"));
    }

    @Test
    public void addDuplicateBankNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> banks.addBank(new Bank("ChibzBank", "100")));
    }

    @Test
    public void bankCountIsTrackedCorrectly() {
        assertEquals(2, banks.getBanks().size());
    }

    @Test
    public void findNonExistentBankReturnsNull() {
        assertNull(banks.findBank("GhostBank"));
    }

    @Test
    public void removeBankDeletesItFromTheList() {
        banks.removeBank("SecondBank");
        assertNull(banks.findBank("SecondBank"));
    }

    @Test
    public void removeNonExistentBankThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> banks.removeBank("GhostBank"));
    }


    @Test
    public void interBankTransferDebitsTheSender() {
        banks.interBankTransfer("ChibzBank", chibzAccount, "SecondBank", secondAccount, 400.0, "1234");
        assertEquals(600.0, chibz.checkBalance(chibzAccount, "1234"));
    }

    @Test
    public void interBankTransferCreditsTheReceiver() {
        banks.interBankTransfer("ChibzBank", chibzAccount, "SecondBank", secondAccount, 400.0, "1234");
        assertEquals(400.0, second.checkBalance(secondAccount, "5678"));
    }

    @Test
    public void interBankTransferWithWrongPinThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> banks.interBankTransfer("ChibzBank", chibzAccount, "SecondBank", secondAccount, 400.0, "0000"));
    }

    @Test
    public void interBankTransferWithInsufficientFundsThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> banks.interBankTransfer("ChibzBank", chibzAccount, "SecondBank", secondAccount, 5000.0, "1234"));
    }

    @Test
    public void interBankTransferWithInvalidSenderBankThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> banks.interBankTransfer("GhostBank", chibzAccount, "SecondBank", secondAccount, 100.0, "1234"));
    }

    @Test
    public void interBankTransferWithInvalidReceiverBankThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> banks.interBankTransfer("ChibzBank", chibzAccount, "GhostBank", secondAccount, 100.0, "1234"));
    }
}
