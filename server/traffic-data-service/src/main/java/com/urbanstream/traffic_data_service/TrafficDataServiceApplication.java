package com.urbanstream.traffic_data_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableKafka
@EnableScheduling
public class TrafficDataServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrafficDataServiceApplication.class, args);
	}

}
