package com.example.flight.controller;

import com.example.flight.model.FlightState;
import com.example.flight.service.FlightDataService;
import com.example.flight.service.HazardService;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/flight")
@CrossOrigin
public class FlightController {

    private final HazardService hazardService = new HazardService();
    private final FlightDataService flightDataService = new FlightDataService();

    @GetMapping("/{icao}")
    public Map<String, Object> getFlightStatus(@PathVariable String icao) {

        FlightState f = flightDataService.getFlightData(icao);

        Map<String, Object> result = new HashMap<>();

        if (f == null) {
            result.put("error", "Flight not found");
            return result;
        }

        String turbulence = hazardService.analyzeTurbulence(f.verticalRate);
        String icing = hazardService.analyzeIcing(f.baroAltitude);
        String risk = hazardService.riskLevel(turbulence, icing);

        result.put("icao", f.icao24);
        result.put("latitude", f.latitude);
        result.put("longitude", f.longitude);
        result.put("altitude", f.baroAltitude);
        result.put("turbulence", turbulence);
        result.put("icing", icing);
        result.put("risk", risk);

        return result;
    }
}