package world;

public enum Position {
    ON_SIDE("лежит на боку"),
    ON_BOTTOM("стоит почти прямо на мели");

    private final String description;

    Position(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}

