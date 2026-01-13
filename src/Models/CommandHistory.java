package Models;

import java.util.ArrayList;
import java.util.List;

public class CommandHistory implements Publisher{
    private List<Command> commands;
    private List<HistoryObserver> observers;

    public CommandHistory() {
        this.commands = new ArrayList<>();
    }

    @Override
    public void registerSubscriber(Subscriber subscriber) {
        observers.add((HistoryObserver) subscriber);
    }

    @Override
    public void unregisterSubscriber(Subscriber subscriber) {
        observers.remove((HistoryObserver) subscriber);
    }

    @Override
    public void notifySubscribers() {
        for (HistoryObserver observer : observers) {
            observer.update();
        }
    }

    public void addCommand(Command command) {
        commands.add(command);
        notifySubscribers();
    }
}
