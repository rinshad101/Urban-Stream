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
@Document(collection = "predictions")
public class Prediction {

    @Id
    private String id;

    private String roadId;
    private double predictedCongestion; // value between 0 and 1
    private String congestionLevel;     // LOW, MODERATE, HIGH

    private LocalDateTime predictionTime;
    private LocalDateTime validUntil;
}
