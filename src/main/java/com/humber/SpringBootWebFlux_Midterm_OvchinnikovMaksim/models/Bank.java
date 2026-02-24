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
@Document(collection = "banks")
public class Bank {
    @Id
    private String id;
    private String name;
    private Employee CEO;
    private List<Branch> branches;
    // We can store a list of IDs or actual objects. For Simplicity in POJO
    // requirement:
    // "One Bank manages multiple Account objects"
    // I'll use IDs or just lists of Checking/Savings
    private List<String> checkingAccountIds;
    private List<String> savingsAccountIds;
}
