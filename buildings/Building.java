package buildings;

public class Building {
    private final String name;
    private final int cost;
    private final int baseRent;
    private final int maintenance;
    public final double upgradeRate;
    private boolean upgraded;

    public Building(String name, int cost, int baseRent, int maintenance, double upgradeRate) {
        this.name = name;
        this.cost = cost;
        this.baseRent = baseRent;
        this.maintenance = maintenance;
        this.upgradeRate = upgradeRate;
        this.upgraded = false;
    }

    public int getRent() {
        return upgraded ? (int) (baseRent * (1 + upgradeRate)) : baseRent;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public int getMaintenance() {
        return maintenance;
    }

    public boolean isUpgraded() {
        return upgraded;
    }

    public boolean upgrade() {
        if (!upgraded) {
            upgraded = true;
            return true;
        }
        return false; // Already upgraded
    }
    @Override
    public String toString() {
        return name + (upgraded ? " (Upgraded)" : "") +
                " | Rent: " + getRent() +
                " | Maintenance: " + maintenance;
    }
}
