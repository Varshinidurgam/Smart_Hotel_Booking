$body = @{
    name = "TestAdmin"
    email = "admin@test.com"
    password = "password"
    role = "ROLE_ADMIN"
} | ConvertTo-Json

$registerResponse = Invoke-RestMethod -Uri "http://localhost:8080/auth/register" -Method Post -Body $body -ContentType "application/json"
Write-Output "Registration:"
Write-Output $registerResponse

$loginBody = @{
    username = "TestAdmin"
    password = "password"
} | ConvertTo-Json

$loginResponse = Invoke-RestMethod -Uri "http://localhost:8080/auth/token" -Method Post -Body $loginBody -ContentType "application/json"
Write-Output "Login:"
Write-Output $loginResponse

$token = $loginResponse.token

$hotelBody = @{
    name = "Curl Hotel"
    location = "Test City"
    description = "Test Description"
    rating = 4.5
    amenities = "Pool"
} | ConvertTo-Json

$hotelResponse = Invoke-RestMethod -Uri "http://localhost:8080/hotels" -Method Post -Headers @{Authorization="Bearer $token"} -Body $hotelBody -ContentType "application/json"
Write-Output "Hotel:"
Write-Output $hotelResponse

$roomBody = @{
    hotelId = 1
    roomNumber = "T-100"
    type = "SUITE"
    price = 100.0
    available = $true
} | ConvertTo-Json

$roomResponse = Invoke-RestMethod -Uri "http://localhost:8080/rooms" -Method Post -Headers @{Authorization="Bearer $token"} -Body $roomBody -ContentType "application/json"
Write-Output "Room:"
Write-Output $roomResponse

$bookingBody = @{
    customerId = 1
    hotelId = 1
    roomId = 1
    checkInDate = "2026-06-01"
    checkOutDate = "2026-06-10"
    totalAmount = 1000.0
} | ConvertTo-Json

$bookingResponse = Invoke-RestMethod -Uri "http://localhost:8080/bookings" -Method Post -Headers @{Authorization="Bearer $token"} -Body $bookingBody -ContentType "application/json"
Write-Output "Booking:"
Write-Output $bookingResponse
