package world;

import exceptions.PathBlockedException;
import java.util.Objects;

public class Bay extends WorldObject {
    private double widthMiles;

    public Bay(String name, double widthMiles) {
        super(name, widthMiles >= 0.1);
        this.widthMiles = widthMiles;
    }

    // Попытка пересечь залив и проверка его ширины
    public void cross() throws PathBlockedException {
        if (blockWay) {
            throw new PathBlockedException("Путь преграждает глубокий залив (" + name + ") шириной " + widthMiles + " мили!");
        }
        System.out.println("Залив (" + name + ") оказался мелким (" + widthMiles + " мили), герой перешёл его вброд.");
    }

    @Override public boolean isReachable() {
        return !blockWay;
    }

    public double getWidthMiles() {
        return widthMiles;
    }

    @Override public int hashCode() {
        return Objects.hash(super.hashCode(), widthMiles);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) { return false; }
        if (o.hashCode() != hashCode()) { return false; }
        if (!super.equals(o)) { return false; }
        Bay other = (Bay) o;
        return Double.compare(this.widthMiles, other.widthMiles) == 0;
    }

    @Override public String toString() {
        return "Bay{name='" + name + "', widthMiles=" + widthMiles + ", blockWay=" + blockWay + "}";
    }
}
