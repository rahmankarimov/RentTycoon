package randomevents;
import java.util.List;

import core.GameState;
import buildings.Building;

public class EarthquakeEvent implements RandomEvent {
    @Override
    public String apply(GameState state) {
        List<Building> buildings = state.getPlayer().getBuildings();
        if (buildings.isEmpty()) return "Earthquake, but you have no buildings.";

        Building lost = buildings.remove((int) (Math.random() * buildings.size()));
        return "Earthquake! You lost " + lost.getName() + "!";
    }
}
