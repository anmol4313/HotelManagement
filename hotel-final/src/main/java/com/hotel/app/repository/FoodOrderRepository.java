package com.hotel.app.repository;

import com.hotel.app.model.FoodOrder;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodOrderRepository extends MongoRepository<FoodOrder, String> {
}
