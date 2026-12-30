
package com.example.myFirstSpring.service;

import org.springframework.stereotype.Service;
import com.example.myFirstSpring.model.Customer;

@Service
public class RetentionRecommendationService {

    public String generateRecommendation(Customer customer) {

        String risk = customer.getRiskLevel();

        if ("HIGH".equalsIgnoreCase(risk)) {

            return "Send a personalised follow-up message " +
                   "and provide a suitable loyalty offer.";

        } else if ("MEDIUM".equalsIgnoreCase(risk)) {

            return "Send a product reminder and recommend " +
                   "relevant products.";

        } else {

            return "Maintain regular engagement and share " +
                   "new product recommendations.";
        }
    }
}

