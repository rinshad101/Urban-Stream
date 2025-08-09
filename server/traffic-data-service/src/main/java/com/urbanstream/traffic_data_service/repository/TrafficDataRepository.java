package com.urbanstream.traffic_data_service.repository;

import com.urbanstream.traffic_data_service.model.TrafficData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrafficDataRepository extends MongoRepository<TrafficData, String> {
    List<TrafficData> findByRoadId(String roadId);
}
