package Controllers;

import Models.Vehicule;

public class CriticalChange extends FleetState {
    CriticalChange(FleetSystem fleetSystem) {
        super(fleetSystem);
    }

    @Override
    boolean isNbVehiculeGreaterThanTen() {
        int count= 0;
        for (Vehicule vehicule : this.fleetSystem.vehicules) {
            if (vehicule.getVehiculeStatus() == VehiculeStatus.AVAILABLE) {
                count ++;
            }
        }
        return count >= 10;
    }

    @Override
    boolean isNbVehiculeMoreThanEightyPercent() {
        int count= 0;
        for (Vehicule vehicule : this.fleetSystem.vehicules) {
            if (vehicule.getVehiculeStatus() == VehiculeStatus.AVAILABLE) {
                count ++;
            }
        }
        return count >= 0.8 * this.fleetSystem.vehicules.size();
    }
}
