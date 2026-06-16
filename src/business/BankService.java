package business;

import exception.AccountNotFoundException;
import exception.InsufficientFundsException;
import exception.InvalidAmountException;
import model.BankAccount;

import java.util.ArrayList;
import java.util.List;

public class BankService {
    private final List<BankAccount> accounts;

    public BankService() {
        this.accounts = new ArrayList<>();
    }

    // Them tai khoan vao he thong
    public void addAccount(BankAccount account) {
        this.accounts.add(account);
    }

    // Ham bo tro: Tim tai khoan theo ID
    public BankAccount findAccount(String accountId) throws AccountNotFoundException {
        for (BankAccount acc : accounts) {
            if (acc.getAccountId().equals(accountId)) {
                return acc;
            }
        }
        throw new AccountNotFoundException("Loi: Tai khoan " + accountId + " khong ton tai!");
    }

    // Chuc nang 1: Gui tien (Deposit)
    public void deposit(String accountId, double amount) throws InvalidAmountException, AccountNotFoundException {
        if (amount <= 0) {
            throw new InvalidAmountException("Loi: So tien gui phai lon hon 0!");
        }
        BankAccount acc = findAccount(accountId);
        acc.setBalance(acc.getBalance() + amount);
    }

    // Chuc nang 2: Rut tien (Withdraw)
    public void withdraw(String accountId, double amount)
            throws InvalidAmountException, InsufficientFundsException, AccountNotFoundException {
        if (amount <= 0) {
            throw new InvalidAmountException("Loi: So tien rut phai lon hon 0!");
        }
        BankAccount acc = findAccount(accountId);
        if (amount > acc.getBalance()) {
            throw new InsufficientFundsException("Loi: Tai khoan " + accountId + " khong du so du!");
        }
        acc.setBalance(acc.getBalance() - amount);
    }

    // Chuc nang 3: Chuyen tien (Transfer)
    public void transfer(String sourceId, String destId, double amount)
            throws InvalidAmountException, InsufficientFundsException, AccountNotFoundException {
        if (amount <= 0) {
            throw new InvalidAmountException("Loi: So tien chuyen phai lon hon 0!");
        }

        // Kiem tra su ton tai cua ca 2 tai khoan truoc khi giao dich
        BankAccount sourceAcc = findAccount(sourceId);
        BankAccount destAcc = findAccount(destId);

        if (amount > sourceAcc.getBalance()) {
            throw new InsufficientFundsException("Loi: Tai khoan nguon " + sourceId + " khong du so du!");
        }

        // Thuc hien tru tien nguon va cong tien dich
        sourceAcc.setBalance(sourceAcc.getBalance() - amount);
        destAcc.setBalance(destAcc.getBalance() + amount);
    }

    // In danh sach tai khoan de kiem tra
    public void printAllAccounts() {
        System.out.println("--- DANH SACH TAI KHOAN HIEU TAI ---");
        for (BankAccount acc : accounts) {
            System.out.println("TK: " + acc.getAccountId() + " | So du: " + acc.getBalance() + " VND");
        }
        System.out.println("------------------------------------");
    }
}