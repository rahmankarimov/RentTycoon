import model.Building;

public class BuildingFactory {
    public static Building createBuildingByName(String name) {
        switch (name) {
            case "Old House":
                return new Building("Old House", 10000, 1000, 400, 0.2); // Basic property
            case "Small Flat":
                return new Building("Small Flat", 30000, 3000, 500, 0.18); // Good early upgrade
            case "Warehouse":
                return new Building("Warehouse", 50000, 6000, 1000, 0.15); // Strong mid-range
            case "Office Space":
                return new Building("Office Space", 75000, 10000, 1500, 0.12); // Solid investment
            case "Villa":
                return new Building("Villa", 150000, 25000, 4000, 0.1); // Wealthy player property
            case "Luxury Penthouse":
                return new Building("Luxury Penthouse", 500000, 100000, 20000, 0.08); // Millionaire level
            case "Shopping Mall":
                return new Building("Shopping Mall", 1000000, 250000, 50000, 0.06); // Ultimate tycoon
            default:
                return null;
        }
    }
}