package com.hotel.app.service;

import com.hotel.app.model.FoodOrder;
import java.util.List;

public interface FoodOrderService {
    FoodOrder createFoodOrder(FoodOrder foodOrder);
    List<FoodOrder> getAllFoodOrders();
    FoodOrder getFoodOrderById(String id);
    FoodOrder updateFoodOrder(String id, FoodOrder foodOrder);
    void deleteFoodOrder(String id);
}
