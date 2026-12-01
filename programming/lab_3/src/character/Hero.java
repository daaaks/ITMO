package character;

import environment.Environment;
import exceptions.InvalidStateException;
import exceptions.PathBlockedException;
import items.Lootable;
import items.SupplyItem;
import java.util.ArrayList;
import java.util.Objects;
import world.Bay;
import world.Boat;
import world.Craft;
import world.Ship;
import world.Tree;
import world.WorldObject;

public class Hero {
    private String name;
    private Emotion emotion = Emotion.CALM;
    private boolean isSleeping = true;
    private Movement movementState = Movement.STAND;
    private WorldObject currentLocation;
    private WorldObject target;
    private ArrayList<SupplyItem> inventory;

    public Hero(String name, WorldObject startLocation) {
        this.name = name;
        this.currentLocation = startLocation;
        this.inventory = new ArrayList<>();
    }

    public void setSleep(boolean isSleeping) {
        if (isSleeping == this.isSleeping) {
            if (isSleeping) {
                System.out.println(this.name + " уже спит!");
            } else {
                System.out.println(this.name + " уже бодрствует!");
            }
        } else {
            this.isSleeping = isSleeping;
            if (isSleeping) {
                System.out.println(this.name + " уснул.");
            } else {
                System.out.println(this.name + " проснулся.");
            }
        }
    }

    public void setEmotion(Emotion emotion) {
        this.emotion = emotion;
        System.out.println(this.name + " теперь испытывает эмоцию: " + emotion);
    }

    public void climbDown(WorldObject groundLocation) {
        if (isSleeping) {
            throw new InvalidStateException(name + " пытается спуститься с дерева во сне!");
        }
        this.currentLocation = groundLocation;
        this.movementState = Movement.WALK;
        System.out.println(name + " спустился с дерева на " + groundLocation.getName() + ".");
    }

    public void moveTo(WorldObject destination) {
        if (isSleeping) {
            throw new InvalidStateException(name + " не может идти, пока спит!");
        }
        this.movementState = Movement.WALK;
        this.currentLocation = destination;
        this.movementState = Movement.STAND;
        System.out.println(name + " добрался до объекта: " + destination.getName() + ".");
    }

    public void setTarget(WorldObject newTarget) {
        if (newTarget == this.target) {
            System.out.println(this.target.getName() + " уже является целью героя " + this.name);
        } else {
            this.target = newTarget;
            System.out.println(this.name + " выбирает целью: " + this.target.getName());
        }
    }



    public WorldObject chooseTarget(ArrayList<WorldObject> targets) {
        if (isSleeping) {
            throw new InvalidStateException(name + " не может выбирать цель во сне!");
        }

        // Локальный класс для оценки и сравнения вариантов маршрута
        class RouteOption {
            private final WorldObject object;
            private final double priorityScore;

            RouteOption(WorldObject object) {
                this.object = object;
                if (!object.isReachable()) {
                    this.priorityScore = -1.0;
                } else if (object instanceof Craft craft) {
                    // Чем ближе судно, тем выше приоритет (чем меньше дистанция, тем больше балл)
                    this.priorityScore = 100.0 / (craft.getDistanceMiles() + 0.1); // добавляем 0.1 в случае если расстояние 0
                } else {
                    this.priorityScore = 10.0;
                }
            }

            boolean isBetterThan(RouteOption other) {
                return other == null || this.priorityScore > other.priorityScore;
            }
        }

        RouteOption bestOption = null;
        for (WorldObject candidate : targets) {
            RouteOption currentOption = new RouteOption(candidate);
            if (currentOption.priorityScore > 0 && currentOption.isBetterThan(bestOption)) {
                bestOption = currentOption;
            }
        }

        if (bestOption != null) {
            setTarget(bestOption.object);
            return bestOption.object;
        }

        return null;
    }

    // сбор припасов
    public void collectSupplies(Lootable lootSource) {
        if (isSleeping) {
            throw new InvalidStateException(name + " не может собирать припасы во сне!");
        }
        SupplyItem item = lootSource.takeSupplies();
        while (item != null) {
            inventory.add(item);
            System.out.println(name + " забрал припас: " + item.name() + " (кол-во: " + item.amount() + ").");
            item = lootSource.takeSupplies();
        }
    }

    // основной метод сюжета героя
    public void exploreIsland(Environment env, Tree ground, Bay bay, Boat boat, Ship ship) {
        setSleep(false);

        if (!env.isSafeToGoOut()) {
            System.out.println("Погода остаётся опасной (" + env.getWeather() + ", " + env.getSeaCondition() + ").");
            System.out.println(name + " решает переждать непогоду в укрытии на дереве.");
            return;
        }

        setEmotion(Emotion.SURPRISED);
        System.out.println("Осмотревшись, " + name + " видит, что " + ship.getName() + " " + ship.getPosition() + ".");

        climbDown(ground);
        setEmotion(Emotion.HOPEFUL);

        ArrayList<WorldObject> visibleTargets = new ArrayList<>();
        visibleTargets.add(ship);
        visibleTargets.add(boat);

        WorldObject firstChoice = chooseTarget(visibleTargets);

        if (firstChoice == boat) {
            try {
                bay.cross();
                moveTo(boat);
                collectSupplies(boat);

                System.out.println("Осмотрев шлюпку, " + name + " решает добраться и до корабля.");
                setTarget(ship);
                moveTo(ship);
                collectSupplies(ship);
            } catch (PathBlockedException e) {
                System.out.println(e.getMessage());
                System.out.println("Путь к шлюпке отрезан водой, поэтому " + name + " поворачивает к кораблю.");
                setTarget(ship);
                moveTo(ship);
                collectSupplies(ship);
            }
        } else {
            moveTo(ship);
            collectSupplies(ship);
        }

        System.out.println("\nИтоги вылазки");
        System.out.println("Собранные припасы в инвентаре (" + name + "): " + inventory);
    }


    public ArrayList<SupplyItem> getInventory() {
        return inventory;
    }

    @Override public int hashCode() {
        return Objects.hash(name, emotion, isSleeping, movementState, inventory);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (o.hashCode() != hashCode()) return false;
        Hero other = (Hero) o;
        return isSleeping == other.isSleeping &&
               emotion == other.emotion &&
               movementState == other.movementState &&
               Objects.equals(name, other.name) &&
               Objects.equals(inventory, other.inventory);
    }

    @Override public String toString() {
        return "Hero{name='" + name + "', emotion=" + emotion + ", location=" + (currentLocation != null ? currentLocation.getName() : "none") + ", inventory=" + inventory + "}";
    }
}
