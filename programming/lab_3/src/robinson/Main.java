package robinson;

import character.Hero;
import environment.*;
import items.SupplyItem;
import java.util.ArrayList;
import world.*;

public class Main {
    public static void main(String[] args) {
        // Создание объектов мира
        Tree shelterTree = new Tree("Большое густое дерево", true, 12.0);
        Tree beach = new Tree("Песчаный берег", false, 0.0);
        Rock coastalRock = new Rock("Прибрежная скала");

        ArrayList<SupplyItem> shipCargo = new ArrayList<>();
        shipCargo.add(new SupplyItem("Ящик сухарей", 5));
        shipCargo.add(new SupplyItem("Бочонок пресной воды", 2));
        shipCargo.add(new SupplyItem("Плотницкие инструменты", 1));

        ArrayList<SupplyItem> boatSupplies = new ArrayList<>();
        boatSupplies.add(new SupplyItem("Запасные вёсла", 2));

        Ship ship = new Ship("Разбитый корабль", false, 2.5, Position.ON_BOTTOM, shipCargo);
        Boat boat = new Boat("Корабельная шлюпка", false, 0.6, "вправо по берегу", boatSupplies);
        Bay bay = new Bay("Узкий морской заливчик", (Math.random() < 0.7) ? 0.5 : 0.05);

        // События среды: ночь -> утро
        Environment env = new Environment(Weather.RAINY, true, SeaCondition.STORM, DayTime.NIGHT);
        env.nightTide(ship, coastalRock);
        env.morningUpdate();

        // Действия героя
        Hero robinson = new Hero("Робинзон", shelterTree);

        // Непроверяемое исключение
        try {
            robinson.climbDown(beach); // Герой ещё спит, сработает InvalidStateException
        } catch (InvalidStateException e) {
            System.out.println("[Проверка состояния]: " + e.getMessage());
        }

        robinson.exploreIsland(env, beach, bay, boat, ship);
    }
}
