package com.example.booking.factory;
import com.example.booking.dto.BookingRequest;
import com.example.booking.strategy.DiscountStrategy;
import org.springframework.stereotype.Component;
import java.util.List;
@Component
public class DiscountFactory{

private final List<DiscountStrategy> strategies;

public DiscountFactory(List<DiscountStrategy> strategies)
{this.strategies=strategies;}

public double calculateDiscount(double amount, BookingRequest request){
return strategies.stream().mapToDouble(s->s.applyDiscount(amount,request)).sum();
}}