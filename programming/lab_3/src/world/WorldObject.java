package world;

import java.util.Objects;

public abstract class WorldObject {
    protected String name;
    protected boolean blockWay;

    public WorldObject(String name, boolean blockWay) {
        this.name = name;
        this.blockWay = blockWay;
    }

    public abstract boolean isReachable();

    public String getName() {
        return name;
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorldObject that = (WorldObject) o;
        return blockWay == that.blockWay && Objects.equals(name, that.name);
    }

    @Override public int hashCode() {
        return Objects.hash(name, blockWay);
    }

    @Override public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', blockWay=" + blockWay + "}";
    }
}

