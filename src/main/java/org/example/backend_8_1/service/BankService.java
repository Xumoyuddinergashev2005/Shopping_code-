package org.example.backend_8_1.service;

import org.example.backend_8_1.model.Account;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    public Account account;

    public BankService(Account account) {
        this.account = account;
    }

    public void withdraw(double amount) {
        if (amount < account.getBalance()) {
            System.out.println(" Number " + account.getNumber() + " balance " + account.getBalance());
            account.setBalance(account.getBalance() - amount);
            System.out.println(" New balance " + account.getBalance());
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            System.out.println(" Number " + account.getNumber() + " balance " + account.getBalance());
            account.setBalance(account.getBalance() + amount);
            System.out.println(" New balance " + account.getBalance());
        }

    }
}
