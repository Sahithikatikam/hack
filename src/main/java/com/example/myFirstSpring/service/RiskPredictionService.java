package com.example.myFirstSpring.service;

import org.springframework.stereotype.Service;

@Service
public class RiskPredictionService {

    public String predictRisk(int daysSinceLastPurchase) {

        if (daysSinceLastPurchase >= 30) {
            return "HIGH";
        }
        else if (daysSinceLastPurchase >= 15) {
            return "MEDIUM";
        }
        else {
            return "LOW";
        }
    }
}