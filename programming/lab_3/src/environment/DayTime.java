package environment;

public enum DayTime {
    NIGHT("ночь"),
    MORNING("утро"),
    AFTERNOON("день"),
    EVENING("вечер");

    private final String description;

    DayTime(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
