package Controllers;

import Models.Vehicule;

import java.util.ArrayList;
import java.util.List;

public class FleetSystem {
    FleetState fleetState;
    List<Vehicule> vehicules = new ArrayList<>();

    void setState(FleetState state){
        this.fleetState = state;
    }


}
