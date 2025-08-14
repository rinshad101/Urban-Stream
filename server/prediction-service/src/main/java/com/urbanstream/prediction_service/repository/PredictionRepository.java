package com.urbanstream.prediction_service.repository;


import com.urbanstream.prediction_service.model.Prediction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PredictionRepository extends MongoRepository<Prediction, String> {

    List<Prediction> findByRoadIdOrderByPredictionTimeDesc(String roadId);
}
