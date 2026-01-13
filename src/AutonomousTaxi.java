public class AutonomousTaxi extends Vehicule {
    public String safety = "safe";
    public String economy= "good";
    public String confort = "confortable";


    @Override
    public String accept(Traitement traitement){
        return traitement.visitAutonomousTaxi(this);

    }
}
