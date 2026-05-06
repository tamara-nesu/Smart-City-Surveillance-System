package project.smartcitysystem.events;

import java.time.LocalDateTime;

public class TrafficDetectorEvent {
    private int nrOfCars;
    private boolean isCrowded;
    private String location;
    private LocalDateTime timeOfTraffic;

    public TrafficDetectorEvent(int nrOfCars, boolean isCrowded, String location, LocalDateTime timeofTraffic) {
        this.nrOfCars = nrOfCars;
        this.isCrowded = isCrowded;
        this.location = location;
        this.timeOfTraffic = timeOfTraffic;
    }

    public int getNrOfCars() {
        return nrOfCars;
    }

    public boolean isCrowded() {
        return isCrowded;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getTimeofTraffic() {
        return timeOfTraffic;
    }
}
