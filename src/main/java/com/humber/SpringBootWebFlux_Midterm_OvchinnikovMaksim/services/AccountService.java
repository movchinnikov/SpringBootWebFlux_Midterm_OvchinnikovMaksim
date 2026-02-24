package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.services;

import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Checking;
import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Savings;
import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.repositories.CheckingRepository;
import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.repositories.SavingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final CheckingRepository checkingRepository;
    private final SavingsRepository savingsRepository;

    // --- Checking Account CRUD ---

    public Flux<Checking> getAllChecking() {
        return checkingRepository.findAll();
    }

    public Mono<Checking> getCheckingById(String id) {
        return checkingRepository.findById(id);
    }

    public Mono<Checking> createChecking(Checking account) {
        return checkingRepository.save(account);
    }

    public Mono<Checking> updateChecking(String id, Checking account) {
        return checkingRepository.findById(id)
                .flatMap(existing -> {
                    existing.setAccountHolder(account.getAccountHolder());
                    existing.setBalance(account.getBalance());
                    existing.setInsufficientFundFee(account.getInsufficientFundFee());
                    return checkingRepository.save(existing);
                });
    }

    public Mono<Void> deleteChecking(String id) {
        return checkingRepository.deleteById(id);
    }

    // --- Savings Account CRUD ---

    public Flux<Savings> getAllSavings() {
        return savingsRepository.findAll();
    }

    public Mono<Savings> getSavingsById(String id) {
        return savingsRepository.findById(id);
    }

    public Mono<Savings> createSavings(Savings account) {
        return savingsRepository.save(account);
    }

    public Mono<Savings> updateSavings(String id, Savings account) {
        return savingsRepository.findById(id)
                .flatMap(existing -> {
                    existing.setAccountHolder(account.getAccountHolder());
                    existing.setBalance(account.getBalance());
                    existing.setInterestRate(account.getInterestRate());
                    return savingsRepository.save(existing);
                });
    }

    public Mono<Void> deleteSavings(String id) {
        return savingsRepository.deleteById(id);
    }
}
