package model;

import exception.InvalidAmountException;
import exception.InsufficientBalanceException;

// Tài khoản tiết kiệm
public class SavingsAccount extends Account {
    private double interestRate; // lãi suất (%)

    public SavingsAccount(String accountNumber, String ownerName, double balance, double interestRate) {
        super(accountNumber, ownerName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) throw new InvalidAmountException("Số tiền rút phải > 0");
        if (amount > balance) throw new InsufficientBalanceException("Không đủ số dư!");
        balance -= amount;
        transactions.add("Rút: -" + amount);
        System.out.println("💸 Rút " + amount + " từ tài khoản tiết kiệm thành công.");
    }

    public void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        transactions.add("Cộng lãi: +" + interest);
        System.out.println("💰 Cộng lãi suất " + interestRate + "% = " + interest);
    }
}
