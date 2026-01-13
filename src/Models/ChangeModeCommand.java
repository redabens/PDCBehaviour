package Models;

public class ChangeModeCommand implements Command{
    private Vehicule vehicule;
    private VehiculeMode newMode;
    private VehiculeMode previousMode;
    private long timestamp;

    public ChangeModeCommand(Vehicule vehicule, VehiculeMode newMode) {
        this.newMode = newMode;
        this.vehicule = vehicule;
        this.timestamp = System.currentTimeMillis();
    }

    @Override
    public void execute() {

    }

    @Override
    public void undo() {

    }

    @Override
    public String getCommandType() {
        return "ChangeMode";
    }

    @Override
    public String getVehicleId() {
        return vehicule.getId();
    }

    @Override
    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String getDescription() {
        return "Change mode of " + vehicule.getId();
    }
}
