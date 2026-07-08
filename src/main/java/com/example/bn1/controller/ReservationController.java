package com.example.bn1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.bn1.entity.FinePayment;
import com.example.bn1.service.ReservationService;

@RestController
@RequestMapping("/bookfine")
@CrossOrigin(origins = "*")
public class ReservationController {

    @Autowired
    private ReservationService reservationSer;

    // CREATE
    @PostMapping("/postfine")
    public FinePayment saveData(@RequestBody FinePayment data) {
        return reservationSer.saveData(data);
    }

    // GET ALL
    @GetMapping("/getfine")
    public List<FinePayment> getData() {
        return reservationSer.getAllData();
    }

    // GET BY ID
    @GetMapping("/getfineid/{id}")
    public FinePayment getUserData(@PathVariable Long id) {
        return reservationSer.getUserDetails(id);
    }

    // UPDATE
    @PutMapping("/updatefine/{id}")
    public FinePayment updateData(@PathVariable Long id,
                                  @RequestBody FinePayment data) {
        return reservationSer.updateDatabase(id, data);
    }

    // DELETE
    @DeleteMapping("/deletefine/{id}")
    public FinePayment deleteData(@PathVariable Long id) {
        return reservationSer.getDelete(id);
    }
}