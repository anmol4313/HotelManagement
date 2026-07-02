package com.hotel.app.controller;

import com.hotel.app.model.CheckOut;
import com.hotel.app.service.CheckOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checkout")
public class CheckOutController {

    private final CheckOutService checkOutService;

    @Autowired
    public CheckOutController(CheckOutService checkOutService) {
        this.checkOutService = checkOutService;
    }

    @PostMapping
    public ResponseEntity<CheckOut> createCheckOut(@RequestBody CheckOut checkOut) {
        return new ResponseEntity<>(checkOutService.createCheckOut(checkOut), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CheckOut>> getAllCheckOuts() {
        return new ResponseEntity<>(checkOutService.getAllCheckOuts(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CheckOut> getCheckOutById(@PathVariable String id) {
        return new ResponseEntity<>(checkOutService.getCheckOutById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CheckOut> updateCheckOut(@PathVariable String id, @RequestBody CheckOut checkOut) {
        return new ResponseEntity<>(checkOutService.updateCheckOut(id, checkOut), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCheckOut(@PathVariable String id) {
        checkOutService.deleteCheckOut(id);
        return new ResponseEntity<>("CheckOut deleted successfully", HttpStatus.OK);
    }
}
