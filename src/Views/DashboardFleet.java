package Views;

import Models.Position;
import Models.Subscriber;

public class DashboardFleet implements Subscriber {

    @Override
    public void update(String id, Position position) {
        displayAlertBattery(id, position);
    }

    private void displayAlertBattery(String id, Position position) {
        System.out.println("Display alert battery: " + id + " " + position.toString());
    }
}
