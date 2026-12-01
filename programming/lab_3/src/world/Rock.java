package world;

import java.util.Objects;

public class Rock extends WorldObject {
    private boolean hasShipNearby;

    public Rock(String name) {
        super(name, true);
        this.hasShipNearby = false;
    }

    public void setShipNearby(boolean hasShipNearby) {
        this.hasShipNearby = hasShipNearby;
    }

    public boolean isShipNearby() {
        return hasShipNearby;
    }

    @Override public boolean isReachable() {
        return hasShipNearby;
    }

    @Override public int hashCode() {
        return Objects.hash(super.hashCode(), hasShipNearby);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) { return false; }
        if (o.hashCode() != hashCode()) { return false; }
        if (!super.equals(o)) { return false; }
        Rock other = (Rock) o;
        return hasShipNearby == other.hasShipNearby;
    }

    @Override public String toString() {
        return "Rock{name='" + name + "', hasShipNearby=" + hasShipNearby + "}";
    }


}
