package com.example.flight.service;

import org.springframework.stereotype.Service;

@Service
public class HazardService {

    public String analyzeTurbulence(double verticalRate) {

        double abs = Math.abs(verticalRate);

        if (abs > 2.5) return "SEVERE TURBULENCE";
        if (abs > 1.0) return "MODERATE TURBULENCE";
        return "CLEAR";
    }

    public String analyzeIcing(double altitude) {

        double temp = 15 - (0.0065 * altitude);

        if (temp < 0 && altitude >= 2000 && altitude <= 7000) {
            return "HIGH ICING RISK";
        }

        return "LOW ICING RISK";
    }

    public String riskLevel(String turbulence, String icing) {

        if (turbulence.contains("SEVERE") || icing.contains("HIGH")) {
            return "DANGER";
        }

        if (turbulence.contains("MODERATE")) {
            return "CAUTION";
        }

        return "SAFE";
    }
}