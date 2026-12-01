package environment;

import java.util.Objects;
import world.Rock;
import world.Ship;

public class Environment {
    private Weather weather;
    private boolean isWindy;
    private SeaCondition seaCondition;
    private DayTime dayTime;

    public Environment(Weather weather, boolean isWindy, SeaCondition seaCondition, DayTime dayTime) {
        this.weather = weather;
        this.isWindy = isWindy;
        this.seaCondition = seaCondition;
        this.dayTime = dayTime;
    }

    public void changeWeather(Weather newWeather) {
        this.weather = newWeather;
    }

    public void changeSeaCondition(SeaCondition newSeaCondition) {
        this.seaCondition = newSeaCondition;
    }

    public void changeDayTime(DayTime newDayTime) {
        this.dayTime = newDayTime;
    }

    public void setWind(boolean type) {
        this.isWindy = type;
    }

    public Weather getWeather() {
        return this.weather;
    }

    public boolean isWindy() {
        return this.isWindy;
    }

    public SeaCondition getSeaCondition() {
        return this.seaCondition;
    }

    public DayTime getDayTime() {
        return this.dayTime;
    }

    public void nightTide(Ship ship, Rock rock) {
        Runnable tideEvent = new Runnable() {
            @Override public void run() {
                System.out.println("Ночью поднялся сильный прилив.");
                ship.drift(1.0);
                ship.stayAfloat();
                ship.setNearRock(rock);
                rock.setShipNearby(true);
            }
        };
        tideEvent.run();
    }

    public void morningUpdate() {
        changeDayTime(DayTime.MORNING);
        if (Math.random() < 0.7) {
            changeWeather(Weather.CLEAR);
            setWind(false);
            changeSeaCondition(SeaCondition.CALM);
        } else {
            changeWeather(Weather.RAINY);
            setWind(true);
            changeSeaCondition(SeaCondition.STORM);
        }
        System.out.println("Наступило " + dayTime + ". Погода: " + weather + ", состояние моря: " + seaCondition + ".");
    }

    public boolean isSafeToGoOut() {
        return !weather.isBadWeather() && seaCondition != SeaCondition.STORM;
    }


    @Override public int hashCode() {
        return Objects.hash(weather, isWindy, seaCondition, dayTime);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (o.hashCode() != hashCode()) return false;
        Environment that = (Environment) o;
        return isWindy == that.isWindy &&
               weather == that.weather &&
               seaCondition == that.seaCondition &&
               dayTime == that.dayTime;
    }

    @Override public String toString() {
        return getClass().getSimpleName() + "{weather='" + weather + "', isWindy=" + isWindy + ", seaCondition='" + seaCondition + "', dayTime='" + dayTime + "'}";
    }
}

