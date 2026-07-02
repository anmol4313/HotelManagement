package com.hotel.app.serviceimpl;

import com.hotel.app.exception.ResourceNotFoundException;
import com.hotel.app.model.FoodOrder;
import com.hotel.app.repository.FoodOrderRepository;
import com.hotel.app.service.FoodOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodOrderServiceImpl implements FoodOrderService {

    private final FoodOrderRepository foodOrderRepository;

    @Autowired
    public FoodOrderServiceImpl(FoodOrderRepository foodOrderRepository) {
        this.foodOrderRepository = foodOrderRepository;
    }

    @Override
    public FoodOrder createFoodOrder(FoodOrder foodOrder) {
        if (foodOrder.getQuantity() != null && foodOrder.getPricePerItem() != null) {
            foodOrder.setTotalPrice(foodOrder.getQuantity() * foodOrder.getPricePerItem());
        }
        return foodOrderRepository.save(foodOrder);
    }

    @Override
    public List<FoodOrder> getAllFoodOrders() {
        return foodOrderRepository.findAll();
    }

    @Override
    public FoodOrder getFoodOrderById(String id) {
        return foodOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodOrder not found with id: " + id));
    }

    @Override
    public FoodOrder updateFoodOrder(String id, FoodOrder updatedFoodOrder) {
        FoodOrder existing = getFoodOrderById(id);
        existing.setRoomNumber(updatedFoodOrder.getRoomNumber());
        existing.setCustomerName(updatedFoodOrder.getCustomerName());
        existing.setFoodItems(updatedFoodOrder.getFoodItems());
        existing.setQuantity(updatedFoodOrder.getQuantity());
        existing.setPricePerItem(updatedFoodOrder.getPricePerItem());
        existing.setOrderDate(updatedFoodOrder.getOrderDate());
        existing.setStatus(updatedFoodOrder.getStatus());
        if (existing.getQuantity() != null && existing.getPricePerItem() != null) {
            existing.setTotalPrice(existing.getQuantity() * existing.getPricePerItem());
        }
        return foodOrderRepository.save(existing);
    }

    @Override
    public void deleteFoodOrder(String id) {
        getFoodOrderById(id);
        foodOrderRepository.deleteById(id);
    }
}
