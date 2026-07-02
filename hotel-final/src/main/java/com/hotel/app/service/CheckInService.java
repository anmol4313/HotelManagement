package com.hotel.app.service;

import com.hotel.app.model.CheckIn;
import java.util.List;

public interface CheckInService {
    CheckIn createCheckIn(CheckIn checkIn);
    List<CheckIn> getAllCheckIns();
    CheckIn getCheckInById(String id);
    CheckIn updateCheckIn(String id, CheckIn checkIn);
    void deleteCheckIn(String id);
}
