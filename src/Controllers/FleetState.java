package Controllers;

public abstract class FleetState {
    FleetSystem fleetSystem;

    FleetState(FleetSystem fleetSystem)
    {
        this.fleetSystem = fleetSystem;
    }
    boolean isNbVehiculeLessThanFive() {
        return false;
    }

    boolean isNbVehiculeGreaterEqThanFive() {
        return false;
    }

    boolean isNbVehiculeMoreThanEightyPercent() {
        return false;
    }

    boolean isNbVehiculeGreaterEqualFive() {
        return false;
    }

    boolean isFullyOperational() {
        return false;
    }
}
