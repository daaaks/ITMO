package world;

import items.Lootable;
import items.SupplyItem;
import java.util.ArrayList;
import java.util.Objects;

public class Ship extends Craft implements Lootable {
    private Position position;
    private Rock nearRock;
    private Hold hold;

    public Ship(String name, boolean isOnWater, double distanceMiles, Position position, ArrayList<SupplyItem> items) {
        super(name, isOnWater, distanceMiles);
        this.position = position;
        this.hold = new Hold(items);
    }

    public void stayAfloat() {
        this.isOnWater = true;
        // С вероятностью 50% корабль встает на мели почти прямо у скалы, иначе — на бок
        if (Math.random() < 0.5) {
            this.position = Position.ON_BOTTOM;
            System.out.println(getName() + " снялся с мели и стоит почти прямо у скалы.");
        } else {
            this.position = Position.ON_SIDE;
            System.out.println(getName() + " прибило к скале, но он сильно накренился на бок.");
        }
    }

    @Override public SupplyItem takeSupplies() {
        return hold.extractItem();
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setNearRock(Rock nearRock) {
        this.nearRock = nearRock;
    }

    // Внутренний класс Hold, трюм корабля
    public class Hold {
        private ArrayList<SupplyItem> items;
        public Hold(ArrayList<SupplyItem> items) {
            this.items = items;
        }
        public boolean isAccessible() {
            return position == Position.ON_BOTTOM;
        }
        public SupplyItem extractItem() {
            if (items == null || items.isEmpty()) {
                return null;
            }
            // Если корабль лежит на боку, с вероятностью 50% предмет заблокирован
            if (!isAccessible() && Math.random() < 0.5) {
                System.out.println("Корабль сильно накренился, до части припасов в трюме не добраться!");
                return null;
            }
            return items.remove(0); // Извлекаем первый предмет из трюма
        }
    }

    @Override public int hashCode() {
        return Objects.hash(super.hashCode(), position);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) { return false; }
        if (o.hashCode() != hashCode()) { return false; }
        if (!super.equals(o)) { return false; }
        Ship other = (Ship) o;
        return position == other.position;
    }

    @Override public String toString() {
        return "Ship{name='" + name + "', position=" + position +
               ", distanceMiles=" + distanceMiles + "}";
    }
}
