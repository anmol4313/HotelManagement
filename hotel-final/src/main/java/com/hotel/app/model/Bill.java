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
@Document(collection = "bills")
public class Bill {

    @Id
    private String id;
    private String roomNumber;
    private String customerName;
    private Double roomRent;
    private Double foodBill;
    private Double extraCharges;
    private Double totalBill;
    private Boolean paid;
    private String billDate;
}
