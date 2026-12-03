package bankAccount;

import java.util.ArrayList;

public class Bank {
    private String name;
    private String bankCode;
    private ArrayList<Account> accounts = new ArrayList<>();
    private int nextSerial = 1;


    public Bank(String name, String bankCode) {
        if (bankCode == null || bankCode.length() != 3) {
            throw new IllegalArgumentException("Bank code must be exactly 3 digits");
        }
        this.name = name;
        this.bankCode = bankCode;
    }

    public String getBankCode() {
        return bankCode;
    }

    public boolean accountExists(String accountNumber) {
        return findAccount(accountNumber) != null;
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public Account registerCustomer(String firstName, String lastName, String pin) {
        String serial = NubanGenerator.formatSerial(nextSerial);
        String accountNumber = NubanGenerator.generateAccountNumber(bankCode, serial);
        Account account = new Account(firstName, lastName, accountNumber, pin);
        accounts.add(account);
        nextSerial++;
        return account;
    }

    public void removeAccount(String accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        account.checkBalance(pin);
        accounts.remove(account);
    }

    public void deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount, String pin) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        account.withdraw(amount, pin);
    }

    public void transfer(String myAccountNumber, String myGuyAccountNumber, double amount, String pin) {
        Account mine = findAccount(myAccountNumber);
        Account myGuy = findAccount(myGuyAccountNumber);
        if (mine == null || myGuy == null) {
            throw new IllegalArgumentException("Account not found");
        }
        mine.withdraw(amount, pin);
        myGuy.deposit(amount);
    }

    public double checkBalance(String accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return account.checkBalance(pin);
    }

    public String getName() {
        return name;
    }
}
