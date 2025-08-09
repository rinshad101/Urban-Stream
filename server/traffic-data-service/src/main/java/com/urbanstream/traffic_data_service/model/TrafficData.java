package com.urbanstream.traffic_data_service.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "traffic_data")
@Getter
@Setter
@Builder
public class TrafficData {

    @Id
    private String id;

    private Location location;
    private String roadId;
    private double speed;
    private int vehicleCount;
    private LocalDateTime timestamp;
}