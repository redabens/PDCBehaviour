package Models;

public class NormalMode extends  VehiculeMode{
    @Override
    public void accelerate(Vehicule vehicule) {
        vehicule.setCurrentSpeed(Math.min(vehicule.getCurrentSpeed() + 5, 70));
    }

    @Override
    public void advanceFrom(Vehicule vehicule, double distanceKm) {
        vehicule.setBatteryLevel(distanceKm);
    }

    @Override
    public double calculateTravelTime(Vehicule vehicule, double distanceKm) {
        return distanceKm / 70.0;
    }
}
