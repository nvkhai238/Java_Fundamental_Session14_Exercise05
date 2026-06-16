package exception;

// Loi khi khong tim thay tai khoan dich hoac nguon trong he thong
public class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) {
        super(message);
    }
}