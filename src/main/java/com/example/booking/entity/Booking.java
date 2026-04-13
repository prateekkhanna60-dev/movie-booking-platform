
package com.example.booking.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity @Data
public class Booking {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private Long userId;
private Long showId;
private int numberOfTickets;
private double totalAmount;
private double discountApplied;
private double finalAmount;
}
