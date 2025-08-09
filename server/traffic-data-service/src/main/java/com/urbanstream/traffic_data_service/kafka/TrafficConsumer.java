package com.urbanstream.traffic_data_service.kafka;

import com.urbanstream.traffic_data_service.model.TrafficData;
import com.urbanstream.traffic_data_service.repository.TrafficDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrafficConsumer {

    private final TrafficDataRepository repository;

    @KafkaListener(topics = "traffic-data", groupId = "traffic-consumer-group")
    public void consume(TrafficData data) {
        repository.save(data);
    }
}
