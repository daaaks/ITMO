package world;

import java.util.Objects;

public abstract class Craft extends WorldObject {
    protected boolean isOnWater;
    protected double distanceMiles;

    public Craft(String name, boolean isOnWater, double distanceMiles) {
        super(name, false);
        this.isOnWater = isOnWater;
        this.distanceMiles = distanceMiles;
    }

    public boolean isOnWater() {
        return isOnWater;
    }

    public double getDistanceMiles() {
        return distanceMiles;
    }

    public void drift(double newDistance) {
        this.isOnWater = true;
        this.distanceMiles = newDistance;
    }

    @Override public boolean isReachable() {
        return !blockWay;
    }

    @Override public int hashCode() {
        return Objects.hash(super.hashCode(), isOnWater, distanceMiles);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) { return false; }
        if (o.hashCode() != hashCode()) { return false; }
        if (!super.equals(o)) { return false; }
        Craft other = (Craft) o;
        return isOnWater == other.isOnWater && this.distanceMiles == other.distanceMiles;
    }

    @Override public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', isOnWater=" + isOnWater + ", distanceMiles=" + distanceMiles + "}";
    }
}
