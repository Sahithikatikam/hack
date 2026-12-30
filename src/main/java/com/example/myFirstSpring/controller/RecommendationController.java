package com.example.myFirstSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    @GetMapping
    public List<Map<String, String>> getRecommendations() {

        return List.of(

            Map.of(
                "customerId", "C001",
                "name", "Rahul",
                "product", "Face Wash",
                "riskLevel", "HIGH",
                "recommendation",
                "Send a personalised follow-up message and provide a suitable loyalty offer."
            ),

            Map.of(
                "customerId", "C002",
                "name", "Priya",
                "product", "Moisturiser",
                "riskLevel", "LOW",
                "recommendation",
                "Maintain regular engagement and share new product recommendations."
            ),

            Map.of(
                "customerId", "C003",
                "name", "Arjun",
                "product", "Sunscreen",
                "riskLevel", "MEDIUM",
                "recommendation",
                "Send a product reminder and recommend relevant products."
            ),

            Map.of(
                "customerId", "C004",
                "name", "Sneha",
                "product", "Face Serum",
                "riskLevel", "HIGH",
                "recommendation",
                "Send a personalised follow-up message and provide a suitable loyalty offer."
            ),

            Map.of(
                "customerId", "C005",
                "name", "Kiran",
                "product", "Face Wash",
                "riskLevel", "LOW",
                "recommendation",
                "Maintain regular engagement and share new product recommendations."
            )
        );
    }
}