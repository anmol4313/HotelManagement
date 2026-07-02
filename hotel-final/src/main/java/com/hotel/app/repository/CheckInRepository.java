package com.hotel.app.repository;

import com.hotel.app.model.CheckIn;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CheckInRepository extends MongoRepository<CheckIn, String> {
}
