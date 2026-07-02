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
@Document(collection = "checkins")
public class CheckIn {

    @Id
    private String id;
    private String customerName;
    private String phone;
    private String email;
    private String address;
    private String roomNumber;
    private String checkInDate;
    private String expectedCheckOutDate;
    private Integer numberOfGuests;
    private String status;
}
