package model;
public class Opponent {
    private int wealth;

    public Opponent(int startingWealth) {
        this.wealth = startingWealth;
    }

    public int getWealth() {
        return wealth;
    }

    public void growWealth() {
        wealth += wealth * 0.05; 
    }

    @Override
    public String toString() {
        return "Kamran Holding Wealth: " + wealth + " AZN";
    }
    
    public void addWealth(int amount) {
        this.wealth += amount;
    }
    
}
