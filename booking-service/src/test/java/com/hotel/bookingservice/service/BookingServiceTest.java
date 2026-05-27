package com.hotel.bookingservice.service;

import com.hotel.bookingservice.entity.Booking;
import com.hotel.bookingservice.feign.RoomClient;
import com.hotel.bookingservice.repository.BookingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private BookingRepository repository;

    @Mock
    private RoomClient roomClient;

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    @InjectMocks
    private BookingService bookingService;

    @Test
    public void testCreateBooking() {
        Booking booking = new Booking(1L, 1L, 1L, 1L, LocalDate.now().plusDays(1), LocalDate.now().plusDays(2), 200.0, "PENDING");
        
        when(repository.save(any(Booking.class))).thenReturn(booking);
        doNothing().when(roomClient).updateAvailability(anyLong(), anyBoolean());
        when(kafkaTemplate.send(anyString(), anyString())).thenReturn(null);

        Booking savedBooking = bookingService.createBooking(booking);

        assertEquals("CONFIRMED", savedBooking.getStatus());
        verify(repository, times(1)).save(booking);
        verify(kafkaTemplate, times(1)).send(eq("notificationTopic"), anyString());
    }

    @Test
    public void testCancelBooking() {
        Booking booking = new Booking(1L, 1L, 1L, 1L, LocalDate.now().plusDays(1), LocalDate.now().plusDays(2), 200.0, "CONFIRMED");
        when(repository.findById(1L)).thenReturn(Optional.of(booking));
        when(repository.save(any(Booking.class))).thenReturn(booking);
        doNothing().when(roomClient).updateAvailability(anyLong(), anyBoolean());

        Booking cancelledBooking = bookingService.cancelBooking(1L);

        assertEquals("CANCELLED", cancelledBooking.getStatus());
        verify(roomClient, times(1)).updateAvailability(1L, true);
    }
}
