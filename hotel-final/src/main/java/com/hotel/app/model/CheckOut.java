package com.hotel.app.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "checkouts")
public class CheckOut {

    @Id
    private String id;
    private String roomNumber;
    private String customerName;
    private String checkInDate;
    private String checkOutDate;
    private Integer totalDays;
    private Double finalBill;
    private String remarks;
}
