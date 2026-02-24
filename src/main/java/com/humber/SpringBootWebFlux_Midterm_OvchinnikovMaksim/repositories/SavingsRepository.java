package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.repositories;

import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Savings;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SavingsRepository extends ReactiveMongoRepository<Savings, String> {
}
