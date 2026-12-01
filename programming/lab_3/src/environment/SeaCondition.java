package environment;

public enum SeaCondition {
    BIG_WAVES("большие волны"),
    CALM("спокойное море"),
    STORM("шторм"),
    SMALL_WAVES("небольшая зыбь");

    private final String description;

    SeaCondition(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return description;
    }
}
