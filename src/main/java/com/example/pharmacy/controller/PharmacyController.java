package com.example.pharmacy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class PharmacyController {

    @GetMapping("/api/pharmacy/health")
    public Map<String, String> health() {
        return Map.of(
                "application", "pharmacy-api",
                "status", "UP",
                "java", Runtime.version().feature() + ""
        );
    }

    @GetMapping("/api/pharmacy/medicines")
    public List<String> getMedicines() {
        return List.of("Paracetamol", "Cetirizine", "Vitamin D");
    }
}
