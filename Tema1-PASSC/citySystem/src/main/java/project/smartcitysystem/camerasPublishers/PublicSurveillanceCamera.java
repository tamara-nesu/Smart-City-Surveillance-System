package project.smartcitysystem.camerasPublishers;

import org.greenrobot.eventbus.EventBus;
import project.smartcitysystem.events.BadBehaviourDetectorEvent;

import java.time.LocalDateTime;

public class PublicSurveillanceCamera {
    private String location;

    public PublicSurveillanceCamera(String location) {
        this.location = location;
    }

    public void detectBadBehaviour(int nrOfPeople, String type) {
        BadBehaviourDetectorEvent event = new BadBehaviourDetectorEvent(
                nrOfPeople,
                this.location,
                LocalDateTime.now(),
                type
        );

        EventBus.getDefault().post(event);
        System.out.println("PublicCamera from " + this.location + " has reported: " + type + ".");
    }
}