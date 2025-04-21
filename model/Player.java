package model;
import java.util.ArrayList;
import java.util.List;

public class Player {
    private int balance;
    private List<Building> buildings;


    private int lastRent = 0;
private int lastMaintenance = 0;


public int getLastRent() {
    return lastRent;
}

public int getLastMaintenance() {
    return lastMaintenance;
}

    public Player(int startingBalance) {
        this.balance = startingBalance;
        this.buildings = new ArrayList<>();
    }

    public void addBalance(int amount) {
        this.balance += amount;
    }
    
    public void deductBalance(int amount) {
        this.balance -= amount;
    }
    
    public int getBalance() {
        return balance;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public boolean buyBuilding(Building building) {
        if (balance >= building.getCost()) {
            buildings.add(building);
            balance -= building.getCost();
            return true;
        }
        return false;
    }

    public boolean upgradeBuilding(Building building) {
        if (buildings.contains(building) && !building.isUpgraded()) {
            int upgradeCost = building.getCost() / 2;
            if (balance >= upgradeCost) {
                if (building.upgrade()) {
                    balance -= upgradeCost;
                    return true;
                }
            }
        }
        return false;

    }
    public boolean sellBuilding(Building building) {
        if (buildings.contains(building)) {
            int sellPrice = (int) (building.getCost() * 0.7); 
            balance += sellPrice;
            buildings.remove(building);
            return true;
        }
        return false;
    }
    
    private List<String> logs = new ArrayList<>();

public void addLog(String entry) {
    logs.add(entry);
}

public List<String> getLogs() {
    return logs;
}


    public int collectRent() {
        int totalRent = buildings.stream().mapToInt(Building::getRent).sum();
        balance += totalRent;
        return totalRent;
    }

    public int payMaintenance() {
        int totalMaintenance = buildings.stream().mapToInt(Building::getMaintenance).sum();
        balance -= totalMaintenance;
        return totalMaintenance;
    }

    public int getNetWorth() {
        int buildingValue = buildings.stream().mapToInt(Building::getCost).sum();
        return balance + buildingValue;
    }

    @Override
    public String toString() {
        return "Balance: " + balance + " AZN | Properties Owned: " + buildings.size();
    }
}
