package com.hotel.paymentservice.service;

import com.hotel.paymentservice.entity.Payment;
import com.hotel.paymentservice.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository repository;

    public Payment processPayment(Payment payment) {
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentStatus("SUCCESS"); // Mocking success
        return repository.save(payment);
    }

    public Payment getPaymentByBooking(Long bookingId) {
        return repository.findByBookingId(bookingId);
    }
}
