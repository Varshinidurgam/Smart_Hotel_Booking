@echo off
echo Starting Smart Hotel Booking Platform...

echo Starting Eureka Server...
start "Eureka Server" cmd /k "cd eureka-server && mvn spring-boot:run"
timeout /t 10

echo Starting Config Server...
start "Config Server" cmd /k "cd config-server && mvn spring-boot:run"
timeout /t 10

echo Starting API Gateway...
start "API Gateway" cmd /k "cd api-gateway-service && mvn spring-boot:run"
timeout /t 10

echo Starting Data Services...
start "Auth Service" cmd /k "cd auth-service && mvn spring-boot:run"
start "Hotel Service" cmd /k "cd hotel-service && mvn spring-boot:run"
start "Room Service" cmd /k "cd room-service && mvn spring-boot:run"
start "Booking Service" cmd /k "cd booking-service && mvn spring-boot:run"
start "Payment Service" cmd /k "cd payment-service && mvn spring-boot:run"
start "Review Service" cmd /k "cd review-service && mvn spring-boot:run"
start "Notification Service" cmd /k "cd notification-service && mvn spring-boot:run"

echo All services are starting up!
pause
