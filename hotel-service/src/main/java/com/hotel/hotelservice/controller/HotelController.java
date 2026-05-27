package com.hotel.hotelservice.controller;

import com.hotel.hotelservice.entity.Hotel;
import com.hotel.hotelservice.service.HotelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private HotelService service;

    @PostMapping
    public Hotel addHotel(@RequestBody @Valid Hotel hotel) {
        return service.addHotel(hotel);
    }

    @GetMapping
    public List<Hotel> getAllHotels() {
        return service.getAllHotels();
    }

    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable Long id) {
        return service.getHotelById(id);
    }

    @GetMapping("/search")
    public List<Hotel> getHotelsByLocation(@RequestParam String location) {
        return service.getHotelsByLocation(location);
    }
}
