package exception;

// Ngoại lệ khi rút quá số dư
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
