package com.humber.SpringBootWebFlux_Midterm_OvchinnikovMaksim.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Check {
    private String checkNumber;
    private double amount;
}
