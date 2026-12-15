package character;

public class Znayka extends Person {
    private static final String NAME = "Знайка";

    public Znayka() {
        super(NAME);
    }

    @Override
    public void reactToFlight(int level) {
        say("Да начнется полет!");
    }

    @Override
    public void onRocketLanded() {
        say("Мы приземлились!");
    }
}
