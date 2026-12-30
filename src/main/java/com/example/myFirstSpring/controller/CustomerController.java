
package com.example.myFirstSpring.controller;

import com.example.myFirstSpring.model.Customer;
import com.example.myFirstSpring.service.RiskPredictionService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final RiskPredictionService riskService;

    public CustomerController(RiskPredictionService riskService) {
        this.riskService = riskService;
    }

    @GetMapping
    public List<Customer> getCustomers() {

        return List.of(
            createCustomer("C001", "Rahul", "Face Wash", 30),
            createCustomer("C002", "Priya", "Moisturiser", 5),
            createCustomer("C003", "Arjun", "Sunscreen", 18),
            createCustomer("C004", "Sneha", "Face Serum", 45),
            createCustomer("C005", "Kiran", "Face Wash", 10)
        );
    }

    private Customer createCustomer(
            String id, String name,
            String product, int days) {

        String risk = riskService.predictRisk(days);

        return new Customer(id, name, product, days, risk);
    }
}

