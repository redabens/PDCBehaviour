package Models;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import Controllers.VehiculeStatus;

public class Vehicule implements Publisher{
    private static final double THRESHOLD_LOWBATTERY = 40;
    private List<Subscriber> subscribers = new ArrayList<Subscriber>();
    private String id;
    private Position position;
    private double batteryLevel;
    private double currentSpeed;
    private VehiculeMode vehiculeMode;
    private VehiculeStatus  vehiculeStatus;
    public void advanceFrom(double distanceKm){
        vehiculeMode.advanceFrom(this, distanceKm);

        position = calculateNewPosition(position, distanceKm);

        if (batteryLevel < THRESHOLD_LOWBATTERY){
            notifySubscribers();
        }
    }

    public Position calculateNewPosition(Position position, double distanceKm){
        // logique
        return new Position(0,0);
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public VehiculeStatus getVehiculeStatus() {
        return vehiculeStatus;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(double currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public VehiculeMode getVehiculeMode() {
        return vehiculeMode;
    }

    public void setVehiculeMode(VehiculeMode vehiculeMode) {
        this.vehiculeMode = vehiculeMode;
    }

    @Override
    public void registerSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unregisterSubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(this.id, this.position);
        }
    }
}
