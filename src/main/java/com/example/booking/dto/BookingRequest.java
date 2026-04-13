package com.example.booking.dto;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
@Data
public class BookingRequest{
private Long userId;
private Long showId;
private List<String> seats;
private LocalDateTime showTime;
}