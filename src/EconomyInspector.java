public class EconomyInspector implements Traitement{
    @Override
    public String visitAutonomousTaxi(AutonomousTaxi vehicule) {
        return vehicule.economy;

    }

    @Override
    public String visitDeliveryVehicule(DeliveryVehicule vehicule) {
        return vehicule.economy;

    }
}
