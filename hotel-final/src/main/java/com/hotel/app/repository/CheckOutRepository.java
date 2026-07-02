package com.hotel.app.repository;

import com.hotel.app.model.CheckOut;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CheckOutRepository extends MongoRepository<CheckOut, String> {
}
