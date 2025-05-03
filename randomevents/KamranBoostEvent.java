package randomevents;
import core.GameState;

/**
 * Event that increases Kamran Holding's wealth by a variable amount
 */
public class KamranBoostEvent implements RandomEvent {
    private int baseBoostAmount;
    
    /**
     * Creates a new KamranBoostEvent with the specified boost amount
     * 
     * @param baseBoostAmount The base amount by which to increase Kamran's wealth
     */
    public KamranBoostEvent(int baseBoostAmount) {
        this.baseBoostAmount = baseBoostAmount;
    }
    
    /**
     * Creates a new KamranBoostEvent with default boost amount of 5000
     */
    public KamranBoostEvent() {
        this(5000);
    }
    
    @Override
    public String apply(GameState state) {
        // Calculate boost amount with some randomness (±20%)
        double randomFactor = 0.8 + (Math.random() * 0.4); // Between 0.8 and 1.2
        int actualBoost = (int)(baseBoostAmount * randomFactor);
        
        state.getOpponent().addWealth(actualBoost);
        return "Kamran Holding received " + actualBoost + " AZN boost!";
    }
}