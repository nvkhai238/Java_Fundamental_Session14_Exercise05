package model;

public class BankAccount {
    private String accountId;
    private double balance;

    // Constructor rong
    public BankAccount() {
    }

    // Constructor day du tham so
    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    // Getter va Setter
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}