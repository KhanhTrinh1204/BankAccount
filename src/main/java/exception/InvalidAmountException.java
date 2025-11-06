package exception;

// Ngoại lệ khi nhập số tiền không hợp lệ
public class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}
