package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "checking_accounts")
public class Checking implements Account {
    @Id
    private String id;
    private String accountHolder;
    private double balance;
    private double insufficientFundFee;

    @Override
    public void deposit(double amount) {
        this.balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        this.balance -= amount;
    }

    @Override
    public void updateBalance(double newBalance) {
        this.balance = newBalance;
    }

    public void processCheck(Check check) {
        if (this.balance >= check.getAmount()) {
            this.balance -= check.getAmount();
        } else {
            this.balance -= (check.getAmount() + insufficientFundFee);
        }
    }
}
