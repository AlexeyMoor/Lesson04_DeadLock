package ait.bank.model;

import java.util.Objects;

public class Account {
    private final int accountNumber;
    private int balance;

    public Account(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void debit(int amount) {
        balance = balance + amount;
    }

    public void credit(int amount) {
        balance = balance - amount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return accountNumber == account.accountNumber;
    }


    @Override
    public int hashCode() {
        return Objects.hashCode(accountNumber);
    }
}
