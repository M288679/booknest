package com.example.bn1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.bn1.entity.BookHoldrequest;
import com.example.bn1.service.FineService;

@RestController
@RequestMapping("/bookhold")
@CrossOrigin(origins = "*")
public class FineController {

    @Autowired
    private FineService fineSer;

    // CREATE HOLD REQUEST
    @PostMapping("/posthold")
    public BookHoldrequest saveData(@RequestBody BookHoldrequest data) {
        return fineSer.saveData(data);
    }

    // GET ALL HOLD REQUESTS
    @GetMapping("/gethold")
    public List<BookHoldrequest> getData() {
        return fineSer.getAllData();
    }

    // GET HOLD REQUEST BY ID
    @GetMapping("/getholdid/{id}")
    public BookHoldrequest getUserData(@PathVariable Long id) {
        return fineSer.getUserDetails(id);
    }

    // UPDATE HOLD REQUEST
    @PutMapping("/updatehold/{id}")
    public BookHoldrequest updateData(@PathVariable Long id,
                                      @RequestBody BookHoldrequest data) {
        return fineSer.updateDatabase(id, data);
    }

    // DELETE HOLD REQUEST
    @DeleteMapping("/deletehold/{id}")
    public BookHoldrequest deleteData(@PathVariable Long id) {
        return fineSer.getDelete(id);
    }
}