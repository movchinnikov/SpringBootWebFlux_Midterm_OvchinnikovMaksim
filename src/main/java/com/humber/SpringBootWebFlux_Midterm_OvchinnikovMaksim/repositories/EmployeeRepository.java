package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.repositories;

import com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models.Employee;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends ReactiveMongoRepository<Employee, String> {
}
