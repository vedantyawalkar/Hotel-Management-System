package com.staywell.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.staywell.model.Hotel;
import com.staywell.model.Customer;
import com.staywell.model.Admin;
import com.staywell.repository.HotelDao;
import com.staywell.repository.CustomerDao;
import com.staywell.repository.AdminDao;

@RestController
@RequestMapping("/debug")
public class DebugController {

    @Autowired
    private HotelDao hotelDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private AdminDao adminDao;

    @GetMapping("/hotel")
    public ResponseEntity<?> getHotelByEmail(@RequestParam String email) {
        Optional<Hotel> h = hotelDao.findByHotelEmail(email);
        return h.isPresent() ? ResponseEntity.ok(h.get()) : ResponseEntity.status(404).body("Hotel not found");
    }

    @GetMapping("/customer")
    public ResponseEntity<?> getCustomerByEmail(@RequestParam String email) {
        Optional<Customer> c = customerDao.findByEmail(email);
        return c.isPresent() ? ResponseEntity.ok(c.get()) : ResponseEntity.status(404).body("Customer not found");
    }

    @GetMapping("/admin")
    public ResponseEntity<?> getAdminByEmail(@RequestParam String email) {
        Optional<Admin> a = adminDao.findByEmail(email);
        return a.isPresent() ? ResponseEntity.ok(a.get()) : ResponseEntity.status(404).body("Admin not found");
    }

}
