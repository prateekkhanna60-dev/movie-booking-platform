package com.example.booking.service;
import com.example.booking.dto.BookingRequest;
import com.example.booking.entity.Booking;
import com.example.booking.factory.DiscountFactory;
import com.example.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
@Service
public class BookingService{
private final DiscountFactory discountFactory;
private final BookingRepository repo;
public BookingService(DiscountFactory f, BookingRepository r){this.discountFactory=f;this.repo=r;}
public Booking createBooking(BookingRequest req){
double price=200;
int count=req.getSeats().size();
double total=price*count;
double discount=discountFactory.calculateDiscount(total,req);
Booking b=new Booking();
b.setUserId(req.getUserId());
b.setShowId(req.getShowId());
b.setNumberOfTickets(count);
b.setTotalAmount(total);
b.setDiscountApplied(discount);
b.setFinalAmount(total-discount);
return repo.save(b);
}}