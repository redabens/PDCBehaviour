package Models;

public class SportMode  extends VehiculeMode{
    @Override
    public void accelerate(Vehicule vehicule) {
        vehicule.setCurrentSpeed(Math.min(vehicule.getCurrentSpeed() + 10, 90));
    }

    @Override
    public void advanceFrom(Vehicule vehicule, double distanceKm) {
        vehicule.setBatteryLevel(distanceKm * 1.4);
    }

    @Override
    public double calculateTravelTime(Vehicule vehicule, double distanceKm) {
        return distanceKm / 90.0;
    }
}
