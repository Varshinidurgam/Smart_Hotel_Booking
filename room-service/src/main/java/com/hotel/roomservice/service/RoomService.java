package com.hotel.roomservice.service;

import com.hotel.roomservice.entity.Room;
import com.hotel.roomservice.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository repository;

    public Room addRoom(Room room) {
        return repository.save(room);
    }

    public List<Room> getRoomsByHotel(Long hotelId) {
        return repository.findByHotelId(hotelId);
    }

    public Room getRoomById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public Room updateAvailability(Long id, boolean available) {
        Room room = getRoomById(id);
        room.setAvailable(available);
        return repository.save(room);
    }
}
