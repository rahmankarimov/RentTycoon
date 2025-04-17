import java.util.Map;

public class GameState {
    private int balance;
    private int turn;
    private Map<String, Boolean> buildings;

    public GameState(int balance, int turn, Map<String, Boolean> buildings) {
        this.balance = balance;
        this.turn = turn;
        this.buildings = buildings;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public Map<String, Boolean> getBuildings() {
        return buildings;
    }

    public void setBuildings(Map<String, Boolean> buildings) {
        this.buildings = buildings;
    }

    @Override
    public String toString() {
        return "GameState{" +
                "balance=" + balance +
                ", turn=" + turn +
                ", buildings=" + buildings +
                '}';
    }
}
