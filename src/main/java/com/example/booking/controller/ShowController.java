package com.example.booking.controller;
import com.example.booking.entity.Show;
import com.example.booking.service.ShowService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/shows")
public class ShowController{
private final ShowService service;
public ShowController(ShowService s){this.service=s;}
@GetMapping
public List<Show> getShows(@RequestParam String city){
return service.getShowsByCity(city);
}}