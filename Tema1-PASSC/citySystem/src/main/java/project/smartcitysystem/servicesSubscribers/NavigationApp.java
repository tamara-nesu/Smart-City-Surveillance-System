package project.smartcitysystem.servicesSubscribers;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import project.smartcitysystem.events.TrafficDetectorEvent;

public class NavigationApp {
    private String app;

    public NavigationApp(String appName) {
        this.app = appName;
        EventBus.getDefault().register(this);
    }

    @Subscribe
    public void onTrafficUpdate(TrafficDetectorEvent event) {
        if (event.isCrowded()) {
            System.out.println("Navigation app: " + app + " , Traffic Jam detected at location: " + event.getLocation()  + " , Nr of cars:" + event.getNrOfCars() + ".");
        }
    }
}