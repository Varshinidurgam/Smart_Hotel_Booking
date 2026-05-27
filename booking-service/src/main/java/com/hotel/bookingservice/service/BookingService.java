package com.hotel.bookingservice.service;

import com.hotel.bookingservice.entity.Booking;
import com.hotel.bookingservice.feign.RoomClient;
import com.hotel.bookingservice.repository.BookingRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class BookingService {
    private static final Logger log = LoggerFactory.getLogger(BookingService.class);

    @Autowired
    private BookingRepository repository;

    @Autowired
    private RoomClient roomClient;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @CircuitBreaker(name = "roomService", fallbackMethod = "fallbackBooking")
    public Booking createBooking(Booking booking) {
        // Mocking check if room is available
        roomClient.updateAvailability(booking.getRoomId(), false);
        booking.setStatus("CONFIRMED");
        Booking savedBooking = repository.save(booking);
        
        try {
            String message = "Booking Created: ID=" + savedBooking.getId() + ", Customer=" + savedBooking.getCustomerId();
            kafkaTemplate.send("notificationTopic", message);
            log.info("Sent Kafka message: {}", message);
        } catch (Exception e) {
            log.error("Failed to send Kafka message, but booking was saved: {}", e.getMessage());
        }
        
        return savedBooking;
    }

    public Booking fallbackBooking(Booking booking, Throwable t) {
        log.error("Booking fallback triggered. Reason: {}", t.getMessage());
        booking.setStatus("FAILED - Room Service link broken: " + t.getMessage());
        return booking;
    }

    public List<Booking> getBookingsByCustomer(Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    public Booking cancelBooking(Long id) {
        Booking booking = repository.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        roomClient.updateAvailability(booking.getRoomId(), true);
        booking.setStatus("CANCELLED");
        Booking savedBooking = repository.save(booking);

        try {
            String message = "Booking Cancelled: ID=" + savedBooking.getId() + ", Customer=" + savedBooking.getCustomerId();
            kafkaTemplate.send("notificationTopic", message);
            log.info("Sent Kafka message: {}", message);
        } catch (Exception e) {
            log.error("Failed to send Kafka message, but cancellation was saved: {}", e.getMessage());
        }

        return savedBooking;
    }
}
