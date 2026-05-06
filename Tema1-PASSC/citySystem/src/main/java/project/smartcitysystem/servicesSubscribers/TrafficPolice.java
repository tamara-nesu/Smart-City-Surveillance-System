package project.smartcitysystem.servicesSubscribers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.EventBus;
import project.smartcitysystem.events.SpeedDetectorEvent;
import java.time.LocalDateTime;

public class TrafficPolice {

    public TrafficPolice() {
        EventBus.getDefault().register(this);
    }

    @Subscribe
    public void onSpeedingDetected(SpeedDetectorEvent event){
        String id = event.getLicensePlate();
        String location = event.getLocation();
        int speed = event.getSpeed();
        LocalDateTime time = event.getTimeOfSpeeding();

        writeTicket(id,speed,location,time);

    }


    private void writeTicket(String licensePlate , int speed , String location , LocalDateTime timeOfSpeeding){
        System.out.println("Ticket from Traffic Police.");
        System.out.println("Car: " + licensePlate + " , Speed: " + speed + " , Location: " + location + " , Time of speeding: " + timeOfSpeeding + "  , has now got a ticket for going with : " +  " " + speed + " km/h." );
    }




}
