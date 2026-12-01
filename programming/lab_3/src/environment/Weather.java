package environment;

public enum Weather {
    RAINY("дождливая"),
    SNOWY("снежная"),
    MISTY("туманная"),
    CLOUDY("облачная"),
    CLEAR("ясная");

    private final String description;

    Weather(String description) {
        this.description = description;
    }

    public boolean isBadWeather() {
        return this == RAINY || this == SNOWY;
    }

    @Override
    public String toString() {
        return description;
    }
}
