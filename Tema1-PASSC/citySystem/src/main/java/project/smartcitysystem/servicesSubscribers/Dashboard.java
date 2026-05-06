package project.smartcitysystem.servicesSubscribers;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import project.smartcitysystem.events.BadBehaviourDetectorEvent;
import project.smartcitysystem.events.SpeedDetectorEvent;

import java.util.HashMap;
import java.util.Map;

public class Dashboard {

    private int nrOfSpeedingFines = 0;
    private int nrOfGarbageFines = 0;

    private Map<String, Integer> incidentsPerLocation = new HashMap<>();

    public Dashboard() {
        EventBus.getDefault().register(this);
    }

    @Subscribe
    public void onSpeedingDetected(SpeedDetectorEvent event) {
        nrOfSpeedingFines++;
        recordIncident(event.getLocation());
        updateDisplay();
    }

    @Subscribe
    public void onBadBehaviourDetected(BadBehaviourDetectorEvent event) {
        if (event.getType().equalsIgnoreCase("Trash")) {
            nrOfGarbageFines++;
        }
        recordIncident(event.getLocation());
        updateDisplay();
    }

    private void recordIncident(String location) {
        incidentsPerLocation.put(location, incidentsPerLocation.getOrDefault(location, 0) + 1);
    }

    private void updateDisplay() {
        System.out.println("Speeding tickets: " + nrOfSpeedingFines);
        System.out.println("Bad behaviour tickets: " + nrOfGarbageFines);
        System.out.println("Map: " + incidentsPerLocation);
    }
}