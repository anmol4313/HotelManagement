package com.hotel.app.serviceimpl;

import com.hotel.app.exception.ResourceNotFoundException;
import com.hotel.app.model.Bill;
import com.hotel.app.repository.BillRepository;
import com.hotel.app.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillServiceImpl implements BillService {

    private final BillRepository billRepository;

    @Autowired
    public BillServiceImpl(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @Override
    public Bill createBill(Bill bill) {
        double roomRent = bill.getRoomRent() != null ? bill.getRoomRent() : 0.0;
        double foodBill = bill.getFoodBill() != null ? bill.getFoodBill() : 0.0;
        double extraCharges = bill.getExtraCharges() != null ? bill.getExtraCharges() : 0.0;
        bill.setTotalBill(roomRent + foodBill + extraCharges);
        return billRepository.save(bill);
    }

    @Override
    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    @Override
    public Bill getBillById(String id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id: " + id));
    }

    @Override
    public Bill updateBill(String id, Bill updatedBill) {
        Bill existing = getBillById(id);
        existing.setRoomNumber(updatedBill.getRoomNumber());
        existing.setCustomerName(updatedBill.getCustomerName());
        existing.setRoomRent(updatedBill.getRoomRent());
        existing.setFoodBill(updatedBill.getFoodBill());
        existing.setExtraCharges(updatedBill.getExtraCharges());
        existing.setPaid(updatedBill.getPaid());
        existing.setBillDate(updatedBill.getBillDate());
        double roomRent = existing.getRoomRent() != null ? existing.getRoomRent() : 0.0;
        double foodBill = existing.getFoodBill() != null ? existing.getFoodBill() : 0.0;
        double extraCharges = existing.getExtraCharges() != null ? existing.getExtraCharges() : 0.0;
        existing.setTotalBill(roomRent + foodBill + extraCharges);
        return billRepository.save(existing);
    }

    @Override
    public void deleteBill(String id) {
        getBillById(id);
        billRepository.deleteById(id);
    }
}
