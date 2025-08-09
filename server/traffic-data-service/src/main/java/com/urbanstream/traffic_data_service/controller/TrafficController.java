package com.urbanstream.traffic_data_service.controller;

import com.urbanstream.traffic_data_service.model.TrafficData;
import com.urbanstream.traffic_data_service.repository.TrafficDataRepository;
import com.urbanstream.traffic_data_service.service.MockTrafficGenerator;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/traffic")
public class TrafficController {

    private final MockTrafficGenerator generator;
    private final TrafficDataRepository repository;

    public TrafficController(MockTrafficGenerator generator, TrafficDataRepository repository) {
        this.generator = generator;
        this.repository = repository;
    }

    @GetMapping("/roads")
    public List<String> getRoads() {
        return List.of("R1", "R2", "R3");
    }

    @GetMapping("/live")
    public List<TrafficData> getLiveData() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "timestamp")).stream()
                .limit(10)
                .collect(Collectors.toList());
    }

    @PostMapping("/mock/start")
    public ResponseEntity<String> startMockData() {
        generator.start();
        return ResponseEntity.ok("Mock traffic generation started.");
    }

    @PostMapping("/mock/stop")
    public ResponseEntity<String> stopMockData() {
        generator.stop();
        return ResponseEntity.ok("Mock traffic generation stopped.");
    }

    @GetMapping("/road/{roadId}")
    public List<TrafficData> getRoadTraffic(@PathVariable String roadId) {
        return repository.findByRoadId(roadId);
    }
}
