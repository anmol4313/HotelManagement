package com.hotel.app.service;

import com.hotel.app.model.Bill;
import java.util.List;

public interface BillService {
    Bill createBill(Bill bill);
    List<Bill> getAllBills();
    Bill getBillById(String id);
    Bill updateBill(String id, Bill bill);
    void deleteBill(String id);
}
