try {
    $bookingBody = @{
        customerId = 1
        hotelId = 1
        roomId = 1
        checkInDate = "2026-06-01"
        checkOutDate = "2026-06-10"
        totalAmount = 1000.0
    } | ConvertTo-Json

    $response = Invoke-RestMethod -Uri "http://localhost:8084/bookings" -Method Post -Body $bookingBody -ContentType "application/json"
    Write-Output $response
} catch {
    Write-Output "Status: $($_.Exception.Response.StatusCode)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    Write-Output "Body: $($reader.ReadToEnd())"
}
