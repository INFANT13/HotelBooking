package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.HotelBooking;
import com.example.demo.repository.HotelBookingRepository;

@RestController
@RequestMapping("/hotel")
public class HotelBookingController {

    @Autowired
    private HotelBookingRepository repository;

    @PostMapping("/add")
    public String addBooking(@RequestBody HotelBooking booking) {
        try {
            repository.save(booking);
            return "Hotel booking added successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while adding booking.";
        }
    }

    @PutMapping("/update")
    public String updateBooking(@RequestBody HotelBooking booking) {
        try {
            repository.save(booking);
            return "Hotel booking updated successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while updating booking.";
        }
    }

    @GetMapping("/all")
    public List<HotelBooking> getAllBookings() {
        try {
            return repository.findAll();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id) {
        try {
            HotelBooking booking = repository.findById(id).orElse(null);
            if (booking != null) {
                repository.delete(booking);
                return "Hotel booking deleted successfully!";
            } else {
                return "Booking not found!";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while deleting booking.";
        }
    }
}