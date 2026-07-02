package com.hotel.app.controller;

import com.hotel.app.model.CheckIn;
import com.hotel.app.service.CheckInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checkin")
public class CheckInController {

    private final CheckInService checkInService;

    @Autowired
    public CheckInController(CheckInService checkInService) {
        this.checkInService = checkInService;
    }

    @PostMapping
    public ResponseEntity<CheckIn> createCheckIn(@RequestBody CheckIn checkIn) {
        return new ResponseEntity<>(checkInService.createCheckIn(checkIn), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CheckIn>> getAllCheckIns() {
        return new ResponseEntity<>(checkInService.getAllCheckIns(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CheckIn> getCheckInById(@PathVariable String id) {
        return new ResponseEntity<>(checkInService.getCheckInById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CheckIn> updateCheckIn(@PathVariable String id, @RequestBody CheckIn checkIn) {
        return new ResponseEntity<>(checkInService.updateCheckIn(id, checkIn), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCheckIn(@PathVariable String id) {
        checkInService.deleteCheckIn(id);
        return new ResponseEntity<>("CheckIn deleted successfully", HttpStatus.OK);
    }
}
