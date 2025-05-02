package randomevents;
import core.GameState;
import buildings.Building;

public class EmergencyMaintenanceEvent implements RandomEvent {
    @Override
    public String apply(GameState state) {
        int penalty = state.getPlayer().getBuildings().stream()
                .mapToInt(Building::getMaintenance).sum();
        state.getPlayer().deductBalance(penalty);
        return "Emergency Maintenance! You paid extra -" + penalty + " AZN.";
    }
}
