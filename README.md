# Smart Hotel Booking Platform

This is a microservices-based hotel booking system built with Spring Boot and Spring Cloud.

## Services
- **Eureka Server**: Port 8761
- **Config Server**: Port 8888
- **API Gateway**: Port 8080
- **Auth Service**: Port 8081
- **Hotel Service**: Port 8082
- **Room Service**: Port 8083
- **Booking Service**: Port 8084
- **Payment Service**: Port 8085
- **Notification Service**: Port 8086
- **Review Service**: Port 8087

## Prerequisites
- Java 17+
- Maven
- MySQL (running on localhost:3306)
- Apache Kafka (running on localhost:9092)

## Getting Started
1. Start MySQL and create the following databases: `auth_db`, `hotel_db`, `room_db`, `booking_db`, `payment_db`, `review_db`.
2. Start Kafka.
3. Run `eureka-server`.
4. Run `config-server`.
5. Start other services in any order.
6. Access services through API Gateway at `http://localhost:8080`.
