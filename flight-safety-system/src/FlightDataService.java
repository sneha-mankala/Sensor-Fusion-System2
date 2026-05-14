package com.example.flight.service;

import com.example.flight.model.FlightState;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class FlightDataService {

    public FlightState getFlightData(String icao24) {

        String url = "https://opensky-network.org/api/states/all?icao24=" + icao24;

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> response =
                restTemplate.getForObject(url, Map.class);

        List<Object> states = (List<Object>) response.get("states");

        if (states == null || states.isEmpty()) {
            return null;
        }

        List<Object> s = (List<Object>) states.get(0);

        FlightState f = new FlightState();

        f.icao24 = (String) s.get(0);
        f.longitude = s.get(5) != null ? ((Number) s.get(5)).doubleValue() : 0;
        f.latitude = s.get(6) != null ? ((Number) s.get(6)).doubleValue() : 0;
        f.baroAltitude = s.get(7) != null ? ((Number) s.get(7)).doubleValue() : 0;
        f.velocity = s.get(9) != null ? ((Number) s.get(9)).doubleValue() : 0;
        f.verticalRate = s.get(11) != null ? ((Number) s.get(11)).doubleValue() : 0;

        return f;
    }
}