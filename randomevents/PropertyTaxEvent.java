package randomevents;
import core.GameState;
import buildings.Building;

/**
 * Event that simulates a property tax increase, requiring
 * payment based on the number and type of owned buildings
 */
public class PropertyTaxEvent implements RandomEvent {
    @Override
    public String apply(GameState state) {
        int buildingCount = state.getPlayer().getBuildings().size();
        if (buildingCount == 0) return "Property tax increase, but you own no properties.";
        
        // Calculate tax based on property values - higher tax for more expensive properties
        int totalTax = state.getPlayer().getBuildings().stream()
                .mapToInt(building -> (int)(building.getCost() * 0.05))
                .sum();
        
        // Apply the tax
        state.getPlayer().deductBalance(totalTax);
        
        return "Property Tax Increase! You paid " + totalTax + " AZN in additional taxes.";
    }
}