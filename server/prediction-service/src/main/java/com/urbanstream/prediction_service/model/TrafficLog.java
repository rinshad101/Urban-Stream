package com.urbanstream.prediction_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "traffic_logs")
public class TrafficLog {

    @Id
    private String id;

    private String roadId;
    private int vehicleCount;
    private double averageSpeed;
    private int roadCapacity;
    private double maxSpeed;

    private LocalDateTime timestamp;
}
