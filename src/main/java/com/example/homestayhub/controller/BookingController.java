package com.example.homestayhub.controller;

import com.example.homestayhub.dto.FrontendMapper;
import com.example.homestayhub.entity.Booking;
import com.example.homestayhub.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(originPatterns = {"http://localhost:*", "https://*.vercel.app"})
@SuppressWarnings({"null", "unchecked"})
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping
    public List<FrontendMapper.BookingDto> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(FrontendMapper::toBookingDto)
                .toList();
    }

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingRepository.save(booking);
    }

    @GetMapping("/{id}")
    public FrontendMapper.BookingDto getBookingById(@PathVariable Long id) {
        return bookingRepository.findById(id)
                .map(FrontendMapper::toBookingDto)
                .orElse(null);
    }
}
