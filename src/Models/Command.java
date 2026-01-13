package Models;

public interface Command {
    void execute();
    void undo();
    String getCommandType();
    String getVehicleId();
    long getTimestamp();
    String getDescription();
}
