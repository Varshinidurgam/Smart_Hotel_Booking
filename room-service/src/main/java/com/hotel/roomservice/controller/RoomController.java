package com.hotel.roomservice.controller;

import com.hotel.roomservice.entity.Room;
import com.hotel.roomservice.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return service.addRoom(room);
    }

    @GetMapping("/hotel/{hotelId}")
    public List<Room> getRoomsByHotel(@PathVariable Long hotelId) {
        return service.getRoomsByHotel(hotelId);
    }

    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Long id) {
        return service.getRoomById(id);
    }

    @PutMapping("/{id}/availability")
    public Room updateAvailability(@PathVariable Long id, @RequestParam boolean available) {
        return service.updateAvailability(id, available);
    }
}
