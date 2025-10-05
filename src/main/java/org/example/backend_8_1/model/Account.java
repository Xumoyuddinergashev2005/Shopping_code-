package org.example.backend_8_1.model;


import org.springframework.stereotype.Component;

import javax.management.StringValueExp;
import java.util.Random;
@Component
public class Account {
    private String number;
    private double balance=100000;

    public Account(Random random) {

        this.number = String.valueOf(random.nextInt(10000, 99999));
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
