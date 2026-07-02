package com.hotel.app.serviceimpl;

import com.hotel.app.exception.ResourceNotFoundException;
import com.hotel.app.model.CheckIn;
import com.hotel.app.repository.CheckInRepository;
import com.hotel.app.service.CheckInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckInServiceImpl implements CheckInService {

    private final CheckInRepository checkInRepository;

    @Autowired
    public CheckInServiceImpl(CheckInRepository checkInRepository) {
        this.checkInRepository = checkInRepository;
    }

    @Override
    public CheckIn createCheckIn(CheckIn checkIn) {
        return checkInRepository.save(checkIn);
    }

    @Override
    public List<CheckIn> getAllCheckIns() {
        return checkInRepository.findAll();
    }

    @Override
    public CheckIn getCheckInById(String id) {
        return checkInRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CheckIn not found with id: " + id));
    }

    @Override
    public CheckIn updateCheckIn(String id, CheckIn updatedCheckIn) {
        CheckIn existing = getCheckInById(id);
        existing.setCustomerName(updatedCheckIn.getCustomerName());
        existing.setPhone(updatedCheckIn.getPhone());
        existing.setEmail(updatedCheckIn.getEmail());
        existing.setAddress(updatedCheckIn.getAddress());
        existing.setRoomNumber(updatedCheckIn.getRoomNumber());
        existing.setCheckInDate(updatedCheckIn.getCheckInDate());
        existing.setExpectedCheckOutDate(updatedCheckIn.getExpectedCheckOutDate());
        existing.setNumberOfGuests(updatedCheckIn.getNumberOfGuests());
        existing.setStatus(updatedCheckIn.getStatus());
        return checkInRepository.save(existing);
    }

    @Override
    public void deleteCheckIn(String id) {
        getCheckInById(id);
        checkInRepository.deleteById(id);
    }
}
