package project.smartcitysystem.servicesSubscribers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import project.smartcitysystem.events.BadBehaviourDetectorEvent;
import java.time.LocalDateTime;

public class LocalPolice {

    public LocalPolice() {
        EventBus.getDefault().register(this);
    }


    @Subscribe
    public void onBadBehaviourDetected(BadBehaviourDetectorEvent event) {

        String location = event.getLocation();
        String type = event.getType();
        LocalDateTime time = event.getTime();
        int nrOfPeople = event.getNrOfPeople();


        writeTicket(location, type, time, nrOfPeople);
    }

    private void writeTicket(String location, String type, LocalDateTime time, int nrOfPeople) {
        System.out.println("Ticket from Local Police.");
        System.out.println("Type of felony: " + type + " , Location: " + location + " , Number of people involved: " + nrOfPeople + " , Time: " + time);
    }
}