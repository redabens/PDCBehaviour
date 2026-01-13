package Controllers;

import Models.Vehicule;

public class Normal extends FleetState {
    Normal(FleetSystem fleetSystem) {
        super(fleetSystem);
    }

    @Override
    boolean isNbVehiculeLessThanFive() {
        int count= 0;
        for (Vehicule vehicule : this.fleetSystem.vehicules) {
            if (vehicule.getVehiculeStatus() == VehiculeStatus.AVAILABLE) {
                count ++;
            }
        }
        return count < 5;
    }
}
