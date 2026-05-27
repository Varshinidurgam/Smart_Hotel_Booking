package com.hotel.notificationservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    @KafkaListener(topics = "notificationTopic", groupId = "notificationGroup")
    public void consumeNotification(String message) {
        log.info("NOTIFICATION RECEIVED: {}", message);
    }
}
