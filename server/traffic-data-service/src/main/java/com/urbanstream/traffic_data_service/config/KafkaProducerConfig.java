package com.urbanstream.traffic_data_service.config;

import com.urbanstream.traffic_data_service.model.TrafficData;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
public class KafkaProducerConfig {

    @Bean
    public KafkaTemplate<String, TrafficData> kafkaTemplate(
            ProducerFactory<String, TrafficData> producerFactory) {
        return new KafkaTemplate<>(producerFactory);
    }
}
