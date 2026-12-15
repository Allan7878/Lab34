package objects;

public interface Flyable {
    void startFlight() throws RocketOperationException;

    void startFlight(int level) throws RocketOperationException;

    void land() throws RocketOperationException;
}
