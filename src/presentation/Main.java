package presentation;

import business.BankService;
import exception.AccountNotFoundException;
import exception.InsufficientFundsException;
import exception.InvalidAmountException;
import model.BankAccount;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankService();

        // Khoi tao tai khoan mau
        bankService.addAccount(new BankAccount("TK001", 1000000)); // 1 trieu
        bankService.addAccount(new BankAccount("TK002", 500000));  // 500 ngan

        System.out.println("=== TRANG THAI BAN DAU ===");
        bankService.printAllAccounts();

        // --- THEST TRUONG HOP 1: GUI TIEN ---
        System.out.println("\n>>> TEST CHUC NANG GUI TIEN:");
        try {
            System.out.println("Nap 200.000 vao TK001...");
            bankService.deposit("TK001", 200000);

            System.out.println("Nap -50.000 vao TK001 (Ky kich ban loi)...");
            bankService.deposit("TK001", -50000);
        } catch (InvalidAmountException | AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // --- TEST TRUONG HOP 2: RUT TIEN ---
        System.out.println("\n>>> TEST CHUC NANG RUT TIEN:");
        try {
            System.out.println("Rut 300.000 tu TK002...");
            bankService.withdraw("TK002", 300000);

            System.out.println("Rut 5.000.000 tu TK002 (Ky kich ban loi thieu tien)...");
            bankService.withdraw("TK002", 5000000);
        } catch (InvalidAmountException | InsufficientFundsException | AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // --- TEST TRUONG HOP 3: CHUYEN TIEN ---
        System.out.println("\n>>> TEST CHUC NANG CHUYEN TIEN:");
        try {
            System.out.println("Chuyen 400.000 tu TK001 sang TK002...");
            bankService.transfer("TK001", "TK002", 400000);

            System.out.println("Chuyen 100.000 sang TK999 (Ky kich ban loi sai tai khoan)...");
            bankService.transfer("TK001", "TK999", 100000);
        } catch (InvalidAmountException | InsufficientFundsException | AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // --- KET QUA CUOI CUNG ---
        System.out.println("\n=== KET QUA SAU CAC GIAO DICH ===");
        bankService.printAllAccounts();
    }
}