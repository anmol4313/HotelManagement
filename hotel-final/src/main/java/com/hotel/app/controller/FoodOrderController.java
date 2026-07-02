package com.hotel.app.controller;

import com.hotel.app.model.FoodOrder;
import com.hotel.app.service.FoodOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodOrderController {

    private final FoodOrderService foodOrderService;

    @Autowired
    public FoodOrderController(FoodOrderService foodOrderService) {
        this.foodOrderService = foodOrderService;
    }

    @PostMapping
    public ResponseEntity<FoodOrder> createFoodOrder(@RequestBody FoodOrder foodOrder) {
        return new ResponseEntity<>(foodOrderService.createFoodOrder(foodOrder), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FoodOrder>> getAllFoodOrders() {
        return new ResponseEntity<>(foodOrderService.getAllFoodOrders(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodOrder> getFoodOrderById(@PathVariable String id) {
        return new ResponseEntity<>(foodOrderService.getFoodOrderById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodOrder> updateFoodOrder(@PathVariable String id, @RequestBody FoodOrder foodOrder) {
        return new ResponseEntity<>(foodOrderService.updateFoodOrder(id, foodOrder), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFoodOrder(@PathVariable String id) {
        foodOrderService.deleteFoodOrder(id);
        return new ResponseEntity<>("Food order deleted successfully", HttpStatus.OK);
    }
}
