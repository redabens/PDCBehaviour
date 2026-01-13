package Models;

import javax.swing.text.Position;

public class Vehicule {
    private String id;
    private Position position;
    private double batteryLevel;
    private double currentSpeed;
    private VehiculeMode vehiculeMode;

    public void advanceFrom(double distanceKm){
        vehiculeMode.advanceFrom(this, distanceKm);

        position = calculateNewPosition(position, distanceKm);
    }

    public Position calculateNewPosition(Position position, double distanceKm){
        // logique
    }

    public double getBatteryLevel() {
        return batteryLevel;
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
}
