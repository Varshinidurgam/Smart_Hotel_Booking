package com.hotel.hotelservice.service;

import com.hotel.hotelservice.entity.Hotel;
import com.hotel.hotelservice.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelRepository repository;

    public Hotel addHotel(Hotel hotel) {
        return repository.save(hotel);
    }

    public List<Hotel> getAllHotels() {
        return repository.findAll();
    }

    public List<Hotel> getHotelsByLocation(String location) {
        return repository.findByLocation(location);
    }

    public Hotel getHotelById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Hotel not found"));
    }
}
