package world;

import java.util.Objects;

public class Tree extends WorldObject {
    private boolean hasShelter;
    private double heightMeters;

    public Tree(String name, boolean hasShelter, double heightMeters) {
        super(name, false);
        this.hasShelter = hasShelter;
        this.heightMeters = heightMeters;
    }

    public boolean hasShelter() {
        return hasShelter;
    }

    public double getHeightMeters() {
        return heightMeters;
    }

    @Override public boolean isReachable() {
        return true;
    }

    @Override public int hashCode() {
        return Objects.hash(super.hashCode(), hasShelter, heightMeters);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) { return false; }
        if (o.hashCode() != hashCode()) { return false; }
        if (!super.equals(o)) { return false; }
        Tree other = (Tree) o;
        return hasShelter == other.hasShelter &&
               Double.compare(this.heightMeters, other.heightMeters) == 0;
    }

    @Override public String toString() {
        return "Tree{name='" + name + "', hasShelter=" + hasShelter + ", heightMeters=" + heightMeters + "}";
    }
}
