package com.hotel.hotelservice.service;

import com.hotel.hotelservice.entity.Hotel;
import com.hotel.hotelservice.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class HotelServiceTest {

    @Mock
    private HotelRepository repository;

    @InjectMocks
    private HotelService hotelService;

    @Test
    public void testAddHotel() {
        Hotel hotel = new Hotel(1L, "Grand Plaza", "New York", "Luxury hotel", 4.5, "Pool, Spa");
        when(repository.save(hotel)).thenReturn(hotel);

        Hotel savedHotel = hotelService.addHotel(hotel);

        assertNotNull(savedHotel);
        assertEquals("Grand Plaza", savedHotel.getName());
        verify(repository, times(1)).save(hotel);
    }

    @Test
    public void testGetHotelById() {
        Hotel hotel = new Hotel(1L, "Grand Plaza", "New York", "Luxury hotel", 4.5, "Pool, Spa");
        when(repository.findById(1L)).thenReturn(Optional.of(hotel));

        Hotel foundHotel = hotelService.getHotelById(1L);

        assertEquals("Grand Plaza", foundHotel.getName());
    }
}
