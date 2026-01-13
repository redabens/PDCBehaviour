public class ConfortInspector implements Traitement{

    @Override
    public String visitAutonomousTaxi(AutonomousTaxi vehicule) {
        return vehicule.confort;

    }

    @Override
    public String visitDeliveryVehicule(DeliveryVehicule vehicule) {
        return "pas Disponible";

    }
}
