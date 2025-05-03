package randomevents;
import java.util.List;
import core.GameState;
import buildings.Building;

/**
 * Event that simulates a market crash, reducing property values
 * and causing financial loss to the player
 */
public class MarketCrashEvent implements RandomEvent {
    @Override
    public String apply(GameState state) {
        List<Building> buildings = state.getPlayer().getBuildings();
        if (buildings.isEmpty()) return "Market crash, but you have no properties affected.";

        // Calculate a penalty based on 25% of the total property value
        int totalPropertyValue = buildings.stream()
                .mapToInt(Building::getCost)
                .sum();
        
        int penalty = (int)(totalPropertyValue * 0.25);
        
        // Cap the penalty to avoid bankrupting the player completely
        int currentBalance = state.getPlayer().getBalance();
        if (penalty > currentBalance * 0.8) {
            penalty = (int)(currentBalance * 0.8);
        }
        
        state.getPlayer().deductBalance(penalty);
        
        return "Market Crash! Property values declined. You lost " + penalty + " AZN in investments.";
    }
}