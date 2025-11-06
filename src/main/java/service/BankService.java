package service;

import model.*;
import exception.*;
import java.util.ArrayList;
import java.util.List;

// Quản lý danh sách tài khoản
public class BankService {
    private List<Account> accounts = new ArrayList<>();

    // Tạo tài khoản mẫu
    public void createSampleAccounts() {
        accounts.add(new SavingsAccount("S001", "Khánh Trịnh", 2000, 5.0));
        accounts.add(new CheckingAccount("C001", "Trịnh Khánh", 1000, 500));
    }

    // Hiển thị danh sách tài khoản
    public void showAllAccounts() {
        for (Account acc : accounts) {
            acc.displayInfo();
        }
    }

    // Tìm tài khoản theo số TK
    private Account findAccount(String accNum) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accNum)) return a;
        }
        return null;
    }

    // Gửi tiền
    public void depositTo(String accNum, double amount) {
        try {
            Account acc = findAccount(accNum);
            if (acc != null) acc.deposit(amount);
            else System.out.println("❌ Không tìm thấy tài khoản!");
        } catch (InvalidAmountException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // Rút tiền
    public void withdrawFrom(String accNum, double amount) {
        try {
            Account acc = findAccount(accNum);
            if (acc != null) acc.withdraw(amount);
            else System.out.println("❌ Không tìm thấy tài khoản!");
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // Xem lịch sử giao dịch
    public void showTransactionHistory(String accNum) {
        Account acc = findAccount(accNum);
        if (acc != null) acc.displayTransactionHistory();
        else System.out.println("❌ Không tìm thấy tài khoản!");
    }
}
