package com.hotel.app.serviceimpl;

import com.hotel.app.exception.ResourceNotFoundException;
import com.hotel.app.model.CheckOut;
import com.hotel.app.repository.CheckOutRepository;
import com.hotel.app.service.CheckOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckOutServiceImpl implements CheckOutService {

    private final CheckOutRepository checkOutRepository;

    @Autowired
    public CheckOutServiceImpl(CheckOutRepository checkOutRepository) {
        this.checkOutRepository = checkOutRepository;
    }

    @Override
    public CheckOut createCheckOut(CheckOut checkOut) {
        return checkOutRepository.save(checkOut);
    }

    @Override
    public List<CheckOut> getAllCheckOuts() {
        return checkOutRepository.findAll();
    }

    @Override
    public CheckOut getCheckOutById(String id) {
        return checkOutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CheckOut not found with id: " + id));
    }

    @Override
    public CheckOut updateCheckOut(String id, CheckOut updatedCheckOut) {
        CheckOut existing = getCheckOutById(id);
        existing.setRoomNumber(updatedCheckOut.getRoomNumber());
        existing.setCustomerName(updatedCheckOut.getCustomerName());
        existing.setCheckInDate(updatedCheckOut.getCheckInDate());
        existing.setCheckOutDate(updatedCheckOut.getCheckOutDate());
        existing.setTotalDays(updatedCheckOut.getTotalDays());
        existing.setFinalBill(updatedCheckOut.getFinalBill());
        existing.setRemarks(updatedCheckOut.getRemarks());
        return checkOutRepository.save(existing);
    }

    @Override
    public void deleteCheckOut(String id) {
        getCheckOutById(id);
        checkOutRepository.deleteById(id);
    }
}
