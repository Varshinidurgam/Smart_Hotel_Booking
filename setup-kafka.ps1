$KafkaDir = "c:\Users\vr360\OneDrive\Desktop\Documents\Smart Hotel Booking Platform\kafka-server"
if (!(Test-Path $KafkaDir)) {
    New-Item -ItemType Directory -Path $KafkaDir | Out-Null
}
Set-Location $KafkaDir

$KafkaUrl = "https://archive.apache.org/dist/kafka/3.7.0/kafka_2.13-3.7.0.tgz"
$ArchiveName = "kafka.tgz"

if (!(Test-Path $ArchiveName)) {
    Write-Output "Downloading Kafka..."
    Invoke-WebRequest -Uri $KafkaUrl -OutFile $ArchiveName
}

if (!(Test-Path "kafka_2.13-3.7.0")) {
    Write-Output "Extracting Kafka..."
    tar -xzf $ArchiveName
}

Write-Output "Done setting up Kafka."
