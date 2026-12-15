package character;

public class Neznayka extends Person {
    public enum Mood {
        SLEEPING,
        CONFUSED,
        LISTENING,
        HAPPY,
        WAITING
    }



    private static final String NAME = "Незнайка";

    private Mood mood = Mood.SLEEPING;
    private boolean awake;
    private boolean decidedToWait;
    private int listenNoiseLevel;

    public void setListenNoiseLevel(int level) {
        if (level < 0 || level > 49) {
            throw new IllegalArgumentException("Порог слуха должен быть от 0 до 49");
        }
        listenNoiseLevel = level;
    }


    public Neznayka() {
        super(NAME);
    }

    public void wakeUp() {
        awake = true;
        mood = Mood.CONFUSED;
        describe("Незнайка проснулся");
    }

    public void realizeFlight() {
        mood = Mood.HAPPY;
    }

    public void decideToWait() {
        if (awake)
        {
            decidedToWait = true;
            mood = Mood.WAITING;
        }
    }

    public void listenToEngine(int rocketNoiseLevel) {
        if (!awake) {
            mood = Mood.SLEEPING;
            setEngineNoiseAudible(false);
            return;
        }

        mood = Mood.LISTENING;
        setEngineNoiseAudible(rocketNoiseLevel >= listenNoiseLevel);
    }

    public Mood getMood() {
        return mood;
    }

    public boolean hasDecidedToWait() {
        return decidedToWait;
    }

    public void expressIndignation() {
        if (awake == false){
            say("Что происходит?");
        }

    }

    @Override
    public void reactToFlight(int levelRocket) {
        describe("Незнайка спит");
    }

    @Override
    public void onRocketLanded() {
    }
}
