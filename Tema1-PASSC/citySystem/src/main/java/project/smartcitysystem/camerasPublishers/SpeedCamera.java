package project.smartcitysystem.camerasPublishers;

import org.greenrobot.eventbus.EventBus;
import project.smartcitysystem.events.SpeedDetectorEvent;

import java.time.LocalDateTime;

public class SpeedCamera {
    private String location;

    public SpeedCamera(String location) {
        this.location = location;
    }


    public void detectSpeeding(String licensePlate, int speed) {
        SpeedDetectorEvent event = new SpeedDetectorEvent(
                licensePlate,
                speed,
                this.location,
                LocalDateTime.now()
        );

        EventBus.getDefault().post(event);
        System.out.println("SpeedCamera from " + this.location + " has reported speed.");
    }
}