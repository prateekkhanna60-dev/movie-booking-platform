package com.example.booking.controller;
import com.example.booking.entity.Show;
import com.example.booking.service.ShowService;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/admin/shows")
public class AdminShowController{
private final ShowService service;
public AdminShowController(ShowService s){this.service=s;}

@PostMapping public Show add(@RequestBody Show s){return service.addShow(s);}

@PutMapping("/{id}") public Show update(@PathVariable Long id,@RequestBody Show s){return service.updateShow(id,s);}

@DeleteMapping("/{id}") public String delete(@PathVariable Long id){service.deleteShow(id);return "Deleted";}

}