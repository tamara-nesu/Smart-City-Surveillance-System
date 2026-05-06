package project.smartcitysystem.events;

import java.time.LocalDateTime;

public class SpeedDetectorEvent {
    private String licensePlate;
    private int speed;
    private String location;
    private LocalDateTime timeOfSpeeding;


    public SpeedDetectorEvent(String licensePlate, int speed, String location, LocalDateTime timeOfSpeeding) {
        this.licensePlate = licensePlate;
        this.speed = speed;
        this.location = location;
        this.timeOfSpeeding = timeOfSpeeding;

    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public int getSpeed() {
        return speed;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getTimeOfSpeeding() {
        return timeOfSpeeding;
    }

}


