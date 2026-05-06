package project.smartcitysystem.main;
import project.smartcitysystem.camerasPublishers.PublicSurveillanceCamera;
import project.smartcitysystem.camerasPublishers.SpeedCamera;
import project.smartcitysystem.camerasPublishers.TrafficCamera;
import project.smartcitysystem.servicesSubscribers.Dashboard;
import project.smartcitysystem.servicesSubscribers.LocalPolice;
import project.smartcitysystem.servicesSubscribers.TrafficPolice;
import project.smartcitysystem.servicesSubscribers.NavigationApp;

public class Main {
    public static void main(String[] args) {

        TrafficPolice trafficPolice = new TrafficPolice();
        LocalPolice localPolice = new LocalPolice();
        Dashboard cityDashboard = new Dashboard();
        NavigationApp waze = new NavigationApp("Waze");


        SpeedCamera radar1 = new SpeedCamera("Piata Traian");
        SpeedCamera radar2 = new SpeedCamera("Complexul Studentesc");
        PublicSurveillanceCamera parkCamera = new PublicSurveillanceCamera("Parcul Dacia");
        TrafficCamera trafficCamera = new TrafficCamera("Bulevardul Vasile Parvan");


        radar1.detectSpeeding("TM-77-TMR", 84);

        parkCamera.detectBadBehaviour(3, "Trash");

        radar2.detectSpeeding("TM-30-NSM", 76);

        trafficCamera.detectTraffic(150, true);
    }
}