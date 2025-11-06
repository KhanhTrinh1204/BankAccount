package model;

import exception.InvalidAmountException;
import exception.InsufficientBalanceException;
import java.util.ArrayList;

// Lớp cha đại diện cho tài khoản chung
public abstract class Account {
    protected String accountNumber;
    protected String ownerName;
    protected double balance;
    protected ArrayList<String> transactions = new ArrayList<>(); // Lưu lịch sử giao dịch

    public Account(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Gửi tiền
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Số tiền nạp phải lớn hơn 0!");
        balance += amount;
        transactions.add("Nạp: +" + amount); // Lưu lịch sử
        System.out.println("✅ Nạp thành công " + amount + " vào tài khoản " + accountNumber);
    }

    // Rút tiền
    public abstract void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException;

    // Hiển thị thông tin tài khoản
    public void displayInfo() {
        System.out.println("Số TK: " + accountNumber + " | Chủ TK: " + ownerName + " | Số dư: " + balance);
    }

    // Hiển thị lịch sử giao dịch
    public void displayTransactionHistory() {
        System.out.println("\n📜 Lịch sử giao dịch của " + ownerName + ":");
        if (transactions.isEmpty()) {
            System.out.println("Chưa có giao dịch nào.");
        } else {
            for (String t : transactions) {
                System.out.println(" - " + t);
            }
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
