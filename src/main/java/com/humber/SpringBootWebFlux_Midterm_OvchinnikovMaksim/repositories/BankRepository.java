package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.repositories;

import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Bank;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankRepository extends ReactiveMongoRepository<Bank, String> {
}
