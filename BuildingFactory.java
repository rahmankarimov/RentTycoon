import model.Building;

public class BuildingFactory {
    public static Building createBuildingByName(String name) {
        switch (name) {
            case "Old House":
                return new Building("Old House", 10000, 1000, 200, 0.2);
            case "Small Flat":
                return new Building("Small Flat", 25000, 2500, 400, 0.3);
            case "Office Space":
                return new Building("Office Space", 50000, 5000, 800, 0.4);
            default:
                return null;
        }
    }
}
