package Models;

public class SendToCommand implements Command{

    private Vehicule vehicule;
    private Position newDestination;
    private Position previousDestination;
    private long timestamp;

    public SendToCommand(Vehicule vehicule, Position destination) {
        this.vehicule = vehicule;
        this.newDestination = destination;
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
        return "SendTo";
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
        return "Send " + vehicule.getId() + " to " + newDestination;
    }
}
