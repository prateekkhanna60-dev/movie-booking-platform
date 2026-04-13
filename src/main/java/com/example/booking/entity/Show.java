
package com.example.booking.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Entity @Data
public class Show {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String movieName;
private String theatreName;
private String city;
private LocalDateTime showTime;
}
