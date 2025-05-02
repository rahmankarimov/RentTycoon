package randomevents;
import java.util.List;

import core.GameState;
import buildings.Building;

public class BonusRentEvent implements RandomEvent {
    @Override
    public String apply(GameState state) {
        List<Building> buildings = state.getPlayer().getBuildings();
        if (buildings.isEmpty()) return "No buildings to apply bonus rent.";

        Building lucky = buildings.get((int) (Math.random() * buildings.size()));
        int bonus = lucky.getRent(); // Rent x2
        state.getPlayer().addBalance(bonus);

        return "Bonus Rent! " + lucky.getName() + " gave extra +" + bonus + " AZN!";
    }
}
