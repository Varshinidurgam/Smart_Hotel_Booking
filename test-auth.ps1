try {
    $body = @{
        name = "TestAdmin2"
        email = "admin2@test.com"
        password = "password"
        role = "ROLE_ADMIN"
    } | ConvertTo-Json
    $registerResponse = Invoke-RestMethod -Uri "http://localhost:8080/auth/register" -Method Post -Body $body -ContentType "application/json"
    Write-Output $registerResponse
} catch {
    Write-Output $_.Exception.Response
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.ReadToEnd()
}
