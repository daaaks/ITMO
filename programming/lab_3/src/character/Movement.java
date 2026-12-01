package character;

public enum Movement {
    WALK("идёт"),
    STAND("стоит");

    private final String description;

    Movement(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

