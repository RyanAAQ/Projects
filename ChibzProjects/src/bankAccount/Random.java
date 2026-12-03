package bankAccount;

import javax.swing.JOptionPane;

public class Random {
    static CentralBank banks = new CentralBank();

    public static void main(String[] args) {
        banks.addBank(new Bank("ChibzBank", "100")); // fictional code for demo
        banks.addBank(new Bank("GTBbank", "058"));  // GTBank CBN code

        JOptionPane.showMessageDialog(null,
                "=== Welcome to the Greatest Banking System To Ever Exist Bruh ===\nAvailable banks: ChibzBank, GTBbank",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE);

        while (true) {
            String menu = """
                    1. Register
                    2. Deposit
                    3. Withdraw
                    4. Intra Bank Transfer
                    5. Inter Bank Transfer
                    6. Check Balance
                    7. Remove Account
                    8. Exit
                    
                    Enter your choice: """;

            String choiceStr = JOptionPane.showInputDialog(null, menu, "Main Menu", JOptionPane.QUESTION_MESSAGE);
            if (choiceStr == null) {
                exitApp();
                return;
            }

            try {
                int choice = Integer.parseInt(choiceStr.trim());
                switch (choice) {
                    case 1 -> register();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> intraTransfer();
                    case 5 -> interTransfer();
                    case 6 -> checkBalance();
                    case 7 -> removeAccount();
                    case 8 -> {
                        exitApp();
                        return;
                    }
                    default -> JOptionPane.showMessageDialog(null, "Invalid option.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static Bank pickBank() {
        String name = JOptionPane.showInputDialog(null, "Bank name:", "Select Bank", JOptionPane.QUESTION_MESSAGE);
        if (name == null) throw new IllegalArgumentException("Operation cancelled.");

        Bank bank = banks.findBank(name.trim());
        if (bank == null) throw new IllegalArgumentException("Bank not found: " + name);
        return bank;
    }

    private static void register() {
        try {
            Bank bank = pickBank();
            String first = JOptionPane.showInputDialog(null, "First name:");
            String last = JOptionPane.showInputDialog(null, "Last name:");
            String pin = JOptionPane.showInputDialog(null, "Enter your 4-digit PIN:");

            if (first == null || last == null || pin == null) return;

            Account account = bank.registerCustomer(first.trim(), last.trim(), pin.trim());
            JOptionPane.showMessageDialog(null, "Success! Account number is: " + account.getNumber(), "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void deposit() {
        try {
            Bank bank = pickBank();
            String number = JOptionPane.showInputDialog(null, "Account number:");
            String amountStr = JOptionPane.showInputDialog(null, "Amount:");

            if (number == null || amountStr == null) return;

            double amount = Double.parseDouble(amountStr.trim());
            bank.deposit(number.trim(), amount);
            JOptionPane.showMessageDialog(null, "Deposit successful.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void withdraw() {
        try {
            Bank bank = pickBank();
            String number = JOptionPane.showInputDialog(null, "Account number:");
            String amountStr = JOptionPane.showInputDialog(null, "Amount:");
            String pin = JOptionPane.showInputDialog(null, "PIN:");

            if (number == null || amountStr == null || pin == null) return;

            double amount = Double.parseDouble(amountStr.trim());
            bank.withdraw(number.trim(), amount, pin.trim());
            JOptionPane.showMessageDialog(null, "Withdrawal successful.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void intraTransfer() {
        try {
            Bank bank = pickBank();
            String sender = JOptionPane.showInputDialog(null, "Your account number:");
            String receiver = JOptionPane.showInputDialog(null, "Recipient account number:");
            String amountStr = JOptionPane.showInputDialog(null, "Amount:");
            String pin = JOptionPane.showInputDialog(null, "PIN:");

            if (sender == null || receiver == null || amountStr == null || pin == null) return;

            double amount = Double.parseDouble(amountStr.trim());
            bank.transfer(sender.trim(), receiver.trim(), amount, pin.trim());
            JOptionPane.showMessageDialog(null, "Transfer successful.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void interTransfer() {
        try {
            String senderBank = JOptionPane.showInputDialog(null, "Your bank name:");
            String senderAccount = JOptionPane.showInputDialog(null, "Your account number:");
            String receiverBank = JOptionPane.showInputDialog(null, "Recipient bank name:");
            String receiverAccount = JOptionPane.showInputDialog(null, "Recipient account number:");
            String amountStr = JOptionPane.showInputDialog(null, "Amount:");
            String pin = JOptionPane.showInputDialog(null, "Your PIN:");

            if (senderBank == null || senderAccount == null || receiverBank == null || receiverAccount == null || amountStr == null || pin == null) return;

            double amount = Double.parseDouble(amountStr.trim());
            banks.interBankTransfer(senderBank.trim(), senderAccount.trim(), receiverBank.trim(), receiverAccount.trim(), amount, pin.trim());
            JOptionPane.showMessageDialog(null, "Inter-bank transfer successful.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void checkBalance() {
        try {
            Bank bank = pickBank();
            String number = JOptionPane.showInputDialog(null, "Account number:");
            String pin = JOptionPane.showInputDialog(null, "PIN:");

            if (number == null || pin == null) return;

            double balance = bank.checkBalance(number.trim(), pin.trim());
            JOptionPane.showMessageDialog(null, "Balance: " + balance, "Balance Info", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void removeAccount() {
        try {
            Bank bank = pickBank();
            String number = JOptionPane.showInputDialog(null, "Account number:");
            String pin = JOptionPane.showInputDialog(null, "PIN:");

            if (number == null || pin == null) return;

            bank.removeAccount(number.trim(), pin.trim());
            JOptionPane.showMessageDialog(null, "Account removed.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void exitApp() {
        JOptionPane.showMessageDialog(null, "Goodbye!", "Exit", JOptionPane.INFORMATION_MESSAGE);
    }
}

