package world;

import items.Lootable;
import items.SupplyItem;
import java.util.ArrayList;
import java.util.Objects;

public class Boat extends Craft implements Lootable{
    private String sideDirection;
    private ArrayList<SupplyItem> supplies;

    public Boat(String name, boolean isOnWater, double distanceMiles, String sideDirection, ArrayList<SupplyItem> supplies) {
        super(name, isOnWater, distanceMiles);
        this.sideDirection = sideDirection;
        this.supplies = supplies;
    }


    @Override public SupplyItem takeSupplies() {
        if (supplies == null || supplies.isEmpty()) {
            return null;
        }
        return supplies.remove(0);
    }

    public String getSideDirection() {
        return sideDirection;
    }

    public void setSupplies(ArrayList<SupplyItem> supplies) {
        this.supplies = supplies;
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) { return false; }
        if (o.hashCode() != hashCode()) { return false; }
        if (!super.equals(o)) { return false; }
        Boat other = (Boat) o;
        return Objects.equals(sideDirection, other.sideDirection) &&
               Objects.equals(supplies, other.supplies);
    }

    @Override public String toString() {
        return "Boat{name='" + name + "', sideDirection='" + sideDirection + "', distanceMiles=" + distanceMiles + "}";
    }

}
