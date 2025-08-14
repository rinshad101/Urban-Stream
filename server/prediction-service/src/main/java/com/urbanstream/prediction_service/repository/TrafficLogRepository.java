package com.urbanstream.prediction_service.repository;


import com.urbanstream.prediction_service.model.TrafficLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface TrafficLogRepository extends MongoRepository<TrafficLog, String> {

    List<TrafficLog> findByRoadIdOrderByTimestampDesc(String roadId);

    List<TrafficLog> findByRoadIdAndTimestampBetweenOrderByTimestampAsc(
            String roadId, LocalDateTime start, LocalDateTime end);
}
