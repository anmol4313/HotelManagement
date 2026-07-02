package com.hotel.app.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "foodorders")
public class FoodOrder {

    @Id
    private String id;
    private String roomNumber;
    private String customerName;
    private List<String> foodItems;
    private Integer quantity;
    private Double pricePerItem;
    private Double totalPrice;
    private String orderDate;
    private String status;
}
