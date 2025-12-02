package ait.bank.service;

import ait.bank.model.Account;

public class Transfer implements Runnable {
    private final Account accountFrom; // счет, с которого снимаются деньги
    private final Account accountTo; // счет, на который зачисляются деньги
    private final int amount;

    public Transfer(Account accountFrom, Account accountTo, int amount) {
        this.accountFrom = accountFrom;
        this.accountTo = accountTo;
        this.amount = amount;
    }

    @Override
    public void run() {
        synchronized (accountFrom.getAccountNumber() < accountTo.getAccountNumber() ? accountFrom : accountTo) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            synchronized (accountTo.getAccountNumber() > accountFrom.getAccountNumber() ? accountTo : accountFrom) {
                if (accountFrom.getBalance() >= amount) {
                    accountFrom.credit(amount);
                    accountTo.debit(amount);
                }
            }
        }
    }
}
