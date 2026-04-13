package com.example.booking.service;
import com.example.booking.entity.Show;
import com.example.booking.repository.ShowRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ShowService{
private final ShowRepository repo;
public ShowService(ShowRepository r){this.repo=r;}
public List<Show> getShowsByCity(String city){return repo.findByCity(city);}
public Show addShow(Show s){return repo.save(s);}

public Show updateShow(Long id, Show u){
Show s=repo.findById(id).orElseThrow();
s.setMovieName(u.getMovieName());
s.setTheatreName(u.getTheatreName());
s.setCity(u.getCity());
s.setShowTime(u.getShowTime());
return repo.save(s);}
public void deleteShow(Long id){repo.deleteById(id);}
}