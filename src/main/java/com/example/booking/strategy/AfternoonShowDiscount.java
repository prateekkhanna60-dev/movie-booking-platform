package com.example.booking.strategy;
import com.example.booking.dto.BookingRequest;
import org.springframework.stereotype.Component;
@Component
public class AfternoonShowDiscount implements DiscountStrategy{
public double applyDiscount(double amount, BookingRequest request){
if(request.getShowTime().getHour()<16){return amount*0.2;}
return 0;
}}