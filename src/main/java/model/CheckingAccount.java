package model;

import exception.InvalidAmountException;
import exception.InsufficientBalanceException;

// Tài khoản thanh toán
public class CheckingAccount extends Account {
    private double overdraftLimit; // hạn mức thấu chi

    public CheckingAccount(String accountNumber, String ownerName, double balance, double overdraftLimit) {
        super(accountNumber, ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) throw new InvalidAmountException("Số tiền rút phải > 0");
        if (amount > balance + overdraftLimit)
            throw new InsufficientBalanceException("Vượt quá hạn mức thấu chi!");
        balance -= amount;
        transactions.add("Rút (thấu chi): -" + amount);
        System.out.println("💳 Rút " + amount + " từ tài khoản thanh toán thành công.");
    }
}
