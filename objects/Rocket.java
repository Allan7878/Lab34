package objects;

import character.Location;
import character.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Rocket implements Flyable {
    public enum RocketState {
        READY,
        IN_FLIGHT,
        LANDED
    }

    private int noiseLevel;
    private final UUID id = UUID.randomUUID();
    private final List<Person> passengers = new ArrayList<>();
    private RocketState state = RocketState.READY;

    public void addPassenger(Person passenger, String compartment) throws RocketOperationException {
        if (passenger == null) {
            throw new IllegalArgumentException("Пассажир не задан");
        }
        if (compartment == null || compartment.isBlank()) {
            throw new IllegalArgumentException("Отсек не задан");
        }
        if (state == RocketState.IN_FLIGHT) {
            throw new RocketOperationException("Посадка", "ракета уже находится в полете");
        }
        if (passengers.contains(passenger)) {
            throw new RocketOperationException("Посадка", "персонаж уже находится в этой ракете");
        }
        if (passenger.isInRocket()) {
            throw new RocketOperationException("Посадка", "персонаж уже находится в другой ракете");
        }

        passengers.add(passenger);
        passenger.boardRocket(new Location("Ракета", compartment));
    }

    public void addPassengers(List<Person> passengers, String compartment)
            throws RocketOperationException {
        if (passengers == null) {
            throw new IllegalArgumentException("Список пассажиров не задан");
        }

        for (Person passenger : passengers) {
            addPassenger(passenger, compartment);
        }
    }

    public void removePassenger(Person passenger, Location destination)
            throws RocketOperationException {
        if (passenger == null) {
            throw new IllegalArgumentException("Пассажир не задан");
        }
        if (destination == null) {
            throw new IllegalArgumentException("Место назначения не задано");
        }
        if (state == RocketState.IN_FLIGHT) {
            throw new RocketOperationException("Высадка", "нельзя покинуть ракету во время полета");
        }
        if (!passengers.remove(passenger)) {
            throw new RocketOperationException("Высадка", "персонаж не находится в этой ракете");
        }

        passenger.leaveRocket(destination);
    }

    @Override
    public void startFlight() throws RocketOperationException {
        startFlight(noiseLevel);
    }

    @Override
    public void startFlight(int level) throws RocketOperationException {
        if (state != RocketState.READY) {
            throw new RocketOperationException("Запуск", "ракета не готова к полету");
        }

        state = RocketState.IN_FLIGHT;
        for (Person passenger : passengers) {
            passenger.onRocketStarted(level);
        }
    }

    @Override
    public void land() throws RocketOperationException {
        if (state != RocketState.IN_FLIGHT) {
            throw new RocketOperationException("Посадка", "ракета не находится в полете");
        }

        state = RocketState.LANDED;
        for (Person passenger : passengers) {
            passenger.onRocketLanded();
        }
    }

    public void prepareForLaunch() throws RocketOperationException {
        if (state != RocketState.LANDED) {
            throw new RocketOperationException("Подготовка", "ракета должна быть на земле");
        }

        state = RocketState.READY;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rocket)) {
            return false;
        }
        Rocket rocket = (Rocket) other;
        return id.equals(rocket.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Rocket{id=" + id
                + ", state=" + state
                + ", passengerCount=" + passengers.size()
                + '}';
    }
    public void setNoiseLevel(int level) {
        if (level < 0 || level > 49) {
            throw new IllegalArgumentException("Уровень шума должен быть от 0 до 49");
        }
        noiseLevel = level;
    }

    public int getNoiseLevel() {
        return noiseLevel;
    }
}
