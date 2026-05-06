package project.smartcitysystem.events;

import java.time.LocalDateTime;

public class BadBehaviourDetectorEvent {
private int nrOfPeople;
private String location;
private LocalDateTime time;
private String type;

public BadBehaviourDetectorEvent(int nrOfPeople, String location, LocalDateTime time, String type) {
    this.nrOfPeople = nrOfPeople;
    this.location = location;
    this.time = time;
    this.type = type;
}

public int getNrOfPeople() {
    return nrOfPeople;
}

public String getLocation() {
    return location;
}

public LocalDateTime getTime() {
    return time;
}

public String getType() {
    return type;
}

}
