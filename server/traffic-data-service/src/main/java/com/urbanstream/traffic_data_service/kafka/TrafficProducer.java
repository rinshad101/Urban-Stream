package com.urbanstream.traffic_data_service.kafka;

import com.urbanstream.traffic_data_service.model.TrafficData;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrafficProducer {

    private final KafkaTemplate<String, TrafficData> kafkaTemplate;
    private static final String TOPIC = "traffic-data";

    public void sendTrafficData(TrafficData data) {
        kafkaTemplate.send(TOPIC, data);
    }
}
