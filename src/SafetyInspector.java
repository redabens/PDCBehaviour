public class SafetyInspector implements Traitement{

    @Override
    public String visitAutonomousTaxi(AutonomousTaxi vehicule) {
        return vehicule.safety;

    }

    @Override
    public String visitDeliveryVehicule(DeliveryVehicule vehicule) {
            return vehicule.safety;

    }
}
