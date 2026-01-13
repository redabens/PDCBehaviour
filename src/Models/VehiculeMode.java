package Models;

public abstract class VehiculeMode {
    public abstract void accelerate(Vehicule vehicule);
    public abstract void advanceFrom(Vehicule vehicule, double distanceKm);
    public abstract double calculateTravelTime(Vehicule vehicule, double distanceKm);
}
