package com.example.booking.controller;
import com.example.booking.dto.BookingRequest;
import com.example.booking.entity.Booking;
import com.example.booking.service.BookingService;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/bookings")
public class BookingController{
private final BookingService service;
public BookingController(BookingService s){this.service=s;}
@PostMapping public Booking book(@RequestBody BookingRequest r){return service.createBooking(r);}
}