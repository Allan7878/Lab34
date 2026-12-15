package character;

import java.util.UUID;

public abstract class Person {
    private final UUID id = UUID.randomUUID();

    private Location location;
    private final String name;
    private boolean inRocket;
    private boolean engineNoiseAudible;

    public Person() {
        this("");
    }

    public Person(String name) {
        this.name = name;
    }

    public void boardRocket(Location location) {
        this.location = location;
        inRocket = true;
    }

    public void leaveRocket(Location destination) {
        location = destination;
        inRocket = false;
    }

    public boolean isInRocket() {
        return inRocket;
    }

    public Location getLocation() {
        return location;
    }

    public String getName() {
        return name;
    }

    protected void setEngineNoiseAudible(boolean audible) {
        engineNoiseAudible = audible;
    }

    public boolean hasHeardEngineNoise() {
        return engineNoiseAudible;
    }

    public void moveTo(Location location) {
        this.location = location;
    }

    public void say() {
        System.out.println("Я " + name);
    }

    public void say(String message) {
        System.out.println(name + ": " + message);
    }

    public void describe(String description) {
        System.out.println("*" + description + "*");
    }

    public void think(String thought) {
        System.out.println(name + " (думает): " + thought);
    }

    public void onRocketStarted(int level) {
        inRocket = true;
        engineNoiseAudible = false;
        reactToFlight(level);
    }


    public abstract void reactToFlight(int levelRocket);

    public abstract void onRocketLanded();

    @Override
    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person person = (Person) other;
        return id.equals(person.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{id=" + id
                + ", name='" + name + '\''
                + ", location=" + location
                + ", inRocket=" + inRocket
                + ", engineNoiseAudible=" + engineNoiseAudible
                + '}';
    }

    public void waitFor(double duration) {
        System.out.printf("* %s подождал %.1f сек. *%n", name, duration);
    }

    public void waitFor() {
        System.out.printf("* %s подождал некоторое время *%n", name);
    }
}
