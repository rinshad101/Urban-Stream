package com.urbanstream.traffic_data_service.service;

import com.urbanstream.traffic_data_service.kafka.TrafficProducer;
import com.urbanstream.traffic_data_service.model.Location;
import com.urbanstream.traffic_data_service.model.TrafficData;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class MockTrafficGenerator {

    private final TrafficProducer producer;
    private final Random random = new Random();
    private final List<String> roads = List.of("R1", "R2", "R3");

    private boolean generate = false;

    @Scheduled(fixedRate = 10000)
    public void generateMockTraffic() {
        if (!generate) return;

        roads.forEach(roadId -> {
            TrafficData data = TrafficData.builder()
                    .roadId(roadId)
                    .location(getRandomLocation(roadId))
                    .vehicleCount(getVehicleCountBasedOnTime())
                    .speed(20 + random.nextInt(40))
                    .timestamp(LocalDateTime.now())
                    .build();

            producer.sendTrafficData(data);
        });
    }

    private int getVehicleCountBasedOnTime() {
        int hour = LocalDateTime.now().getHour();
        if ((hour >= 8 && hour <= 10) || (hour >= 17 && hour <= 19)) {
            return 30 + random.nextInt(30); // Rush hour
        } else {
            return 5 + random.nextInt(20); // Normal
        }
    }

    private Location getRandomLocation(String roadId) {
        return switch (roadId) {
            case "R1" -> new Location(40.7128, -74.0060);
            case "R2" -> new Location(34.0522, -118.2437);
            case "R3" -> new Location(51.5074, -0.1278);
            default -> new Location(0, 0);
        };
    }

    public void start() {
        generate = true;
    }

    public void stop() {
        generate = false;
    }
}
