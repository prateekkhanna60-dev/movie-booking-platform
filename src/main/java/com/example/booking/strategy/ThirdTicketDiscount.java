package com.example.booking.strategy;
import com.example.booking.dto.BookingRequest;
import org.springframework.stereotype.Component;
@Component
public class ThirdTicketDiscount implements DiscountStrategy{
public double applyDiscount(double amount, BookingRequest request){
if(request.getSeats().size()>=3){
double price=amount/request.getSeats().size();
return price*0.5;
}
return 0;
}}