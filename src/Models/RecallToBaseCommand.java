package Models;

public class RecallToBaseCommand implements Command {
        private Vehicule vehicule;
        private Position basePosition;
        private Position previousDestination;
        private String previousStatus;
        private long timestamp;

        public RecallToBaseCommand(Vehicule vehicule, Position basePosition) {
            this.vehicule = vehicule;
            this.basePosition = basePosition;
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
        return "RecallToBase";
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
        return "Recall " + vehicule.getId() + " to base";
    }
}
