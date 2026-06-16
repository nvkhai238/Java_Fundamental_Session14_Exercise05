package exception;

// Loi khi so tien nhap vao <= 0 hoac khong hop le
public class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}