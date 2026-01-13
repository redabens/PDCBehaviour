package Models;

public class EcoMode extends VehiculeMode{
    @Override
    public void accelerate(Vehicule vehicule) {
        vehicule.setCurrentSpeed(Math.min(vehicule.getCurrentSpeed() + 5, 50));
    }

    @Override
    public void advanceFrom(Vehicule vehicule, double distanceKm) {
        vehicule.setBatteryLevel(distanceKm * 0.7);
    }

    @Override
    public double calculateTravelTime(Vehicule vehicule, double distanceKm) {
        return distanceKm / 50.0;
    }
}
