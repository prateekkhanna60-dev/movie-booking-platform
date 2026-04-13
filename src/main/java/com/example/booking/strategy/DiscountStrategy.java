package com.example.booking.strategy;
import com.example.booking.dto.BookingRequest;
public interface DiscountStrategy{
double applyDiscount(double amount, BookingRequest request);
}