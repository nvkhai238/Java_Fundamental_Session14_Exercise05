package exception;

// Loi khi tai khoan khong du so du de thuc hien giao dich
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}