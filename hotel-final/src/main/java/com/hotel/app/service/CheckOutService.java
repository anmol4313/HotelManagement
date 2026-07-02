package com.hotel.app.service;

import com.hotel.app.model.CheckOut;
import java.util.List;

public interface CheckOutService {
    CheckOut createCheckOut(CheckOut checkOut);
    List<CheckOut> getAllCheckOuts();
    CheckOut getCheckOutById(String id);
    CheckOut updateCheckOut(String id, CheckOut checkOut);
    void deleteCheckOut(String id);
}
