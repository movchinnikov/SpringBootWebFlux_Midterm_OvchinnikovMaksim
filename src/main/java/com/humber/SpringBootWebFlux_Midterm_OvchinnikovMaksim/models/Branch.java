package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "branches")
public class Branch {
    @Id
    private String id;
    private String bankId;
    private Employee manager;
    private List<Employee> employees;

    public List<Employee> getEmployees() {
        return employees;
    }
}
