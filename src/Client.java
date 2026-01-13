public class Client {
    public static void main(String[] args) {
        Traitement confortInspector = new ConfortInspector();
        Traitement economyInspector = new EconomyInspector();
        Traitement safetyInspector = new SafetyInspector();


        AutonomousTaxi v1 = new AutonomousTaxi();
        DeliveryVehicule v2 = new DeliveryVehicule();

        String safety = v1.accept(safetyInspector);
        System.out.println("safety of taxi: "+ safety);

        String confort = v1.accept(confortInspector);
        System.out.println("confort of taxi: "+ confort);

        String economy = v1.accept(economyInspector);
        System.out.println("economy of taxi: "+ economy);

        String safetyVehicule = v2.accept(safetyInspector);
        System.out.println("safety of Vehicule: "+ safetyVehicule);

        String confortVehicule = v2.accept(confortInspector);
        System.out.println("confort of Vehicule: "+ confortVehicule);

        String economyVehicule = v2.accept(economyInspector);
        System.out.println("economy of Vehicule: "+ economyVehicule);

    }
}
