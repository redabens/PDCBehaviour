package Models;

public interface Publisher {
    void registerSubscriber(Subscriber subscriber);
    void unregisterSubscriber(Subscriber subscriber);
    void notifySubscribers();
}
