package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models;

public interface Account {
    String getAccountHolder();

    double getBalance();

    void setBalance(double balance);

    void deposit(double amount);

    void withdraw(double amount);

    void updateBalance(double newBalance);
}
