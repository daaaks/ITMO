package character;

public enum Emotion {
    SURPRISED("удивление"),
    HOPEFUL("надежда"),
    CALM("спокойствие");

    private final String description;

    Emotion(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

