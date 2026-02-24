package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.controllers;

import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Checking;
import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Savings;
import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.services.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    // --- Checking Account Endpoints ---

    @GetMapping("/checking")
    public Flux<Checking> getAllChecking() {
        return accountService.getAllChecking();
    }

    @GetMapping("/checking/{id}")
    public Mono<Checking> getCheckingById(@PathVariable String id) {
        return accountService.getCheckingById(id);
    }

    @PostMapping("/checking")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Checking> createChecking(@RequestBody Checking account) {
        return accountService.createChecking(account);
    }

    @PutMapping("/checking/{id}")
    public Mono<Checking> updateChecking(@PathVariable String id, @RequestBody Checking account) {
        return accountService.updateChecking(id, account);
    }

    @DeleteMapping("/checking/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteChecking(@PathVariable String id) {
        return accountService.deleteChecking(id);
    }

    // --- Savings Account Endpoints ---

    @GetMapping("/savings")
    public Flux<Savings> getAllSavings() {
        return accountService.getAllSavings();
    }

    @GetMapping("/savings/{id}")
    public Mono<Savings> getSavingsById(@PathVariable String id) {
        return accountService.getSavingsById(id);
    }

    @PostMapping("/savings")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Savings> createSavings(@RequestBody Savings account) {
        return accountService.createSavings(account);
    }

    @PutMapping("/savings/{id}")
    public Mono<Savings> updateSavings(@PathVariable String id, @RequestBody Savings account) {
        return accountService.updateSavings(id, account);
    }

    @DeleteMapping("/savings/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteSavings(@PathVariable String id) {
        return accountService.deleteSavings(id);
    }
}
