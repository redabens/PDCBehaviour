package Controllers;

import Models.Vehicule;

public class Maintenance extends FleetState{
    Maintenance(FleetSystem fleetSystem) {
        super(fleetSystem);
    }

    @Override
    boolean isFullyOperational() {
        int count= 0;
        for (Vehicule vehicule : this.fleetSystem.vehicules) {
            if (vehicule.getVehiculeStatus() == VehiculeStatus.AVAILABLE) {
                count ++;
            }
        }
        return count ==this.fleetSystem.vehicules.size();
    }

    @Override
    boolean isNbVehiculeGreaterEqThanFive() {

        int count= 0;
        for (Vehicule vehicule : this.fleetSystem.vehicules) {
            if (vehicule.getVehiculeStatus() == VehiculeStatus.AVAILABLE) {
                count ++;
            }
        }
        return count >=5;

    }
}
