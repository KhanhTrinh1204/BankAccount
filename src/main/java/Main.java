import service.BankService;
import java.util.Scanner;

// Chương trình chính chạy trong console
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();
        bank.createSampleAccounts();

        int choice;
        do {
            System.out.println("\n=== MENU NGÂN HÀNG ===");
            System.out.println("1. Xem danh sách tài khoản");
            System.out.println("2. Gửi tiền");
            System.out.println("3. Rút tiền");
            System.out.println("4. Xem lịch sử giao dịch");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bank.showAllAccounts();
                    break;
                case 2:
                    System.out.print("Nhập số TK: ");
                    String accNum1 = sc.next();
                    System.out.print("Nhập số tiền gửi: ");
                    double dep = sc.nextDouble();
                    bank.depositTo(accNum1, dep);
                    break;
                case 3:
                    System.out.print("Nhập số TK: ");
                    String accNum2 = sc.next();
                    System.out.print("Nhập số tiền rút: ");
                    double wd = sc.nextDouble();
                    bank.withdrawFrom(accNum2, wd);
                    break;
                case 4:
                    System.out.print("Nhập số TK: ");
                    String accNum3 = sc.next();
                    bank.showTransactionHistory(accNum3);
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("❌ Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

        sc.close();
    }
}
