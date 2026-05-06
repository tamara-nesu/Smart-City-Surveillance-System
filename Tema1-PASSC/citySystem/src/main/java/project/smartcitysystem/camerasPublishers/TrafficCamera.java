package project.smartcitysystem.camerasPublishers;

import org.greenrobot.eventbus.EventBus;
import project.smartcitysystem.events.TrafficDetectorEvent;

import java.time.LocalDateTime;

public class TrafficCamera {
    private String location;

    public TrafficCamera(String location) {
        this.location = location;
    }

    public void detectTraffic(int nrOfCars, boolean isCrowded) {
        TrafficDetectorEvent event = new TrafficDetectorEvent(
                nrOfCars,
                isCrowded,
                this.location,
                LocalDateTime.now()
        );

        EventBus.getDefault().post(event);
        System.out.println("TrafficCamera from " + this.location + " has sent an update.");
    }
}