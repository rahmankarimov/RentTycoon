package core;
import java.util.concurrent.ThreadLocalRandom;

import buildings.Building;
import model.Player;
import randomevents.BonusRentEvent;
import randomevents.EarthquakeEvent;
import randomevents.EmergencyMaintenanceEvent;
import randomevents.KamranBoostEvent;
import randomevents.MarketCrashEvent;
import randomevents.PropertyTaxEvent;
import randomevents.RandomEvent;

/**
 * Manages game logic and rules, including difficulty settings and random events.
 */
public class GameEngine {
    public GameState gameState;
    private String difficulty;
    private int randomEventChance; // Percentage chance of random event
    private int kamranBoostAmount; // Base amount for Kamran Holding boosts
    
    public GameEngine(GameState gameState) {
        this.gameState = gameState;
        this.randomEventChance = 20; // Default 20% chance
        this.kamranBoostAmount = 5000; // Default 5000 AZN
    }

    public boolean buyBuilding(Building building) {
        return gameState.getPlayer().buyBuilding(building);
    }
    
    /**
     * Applies appropriate settings based on the selected difficulty level
     */
    private void applyDifficultySettings() {
        Player player = gameState.getPlayer();

        switch (difficulty) {
            case "Easy":
                player.setBalance(100_000);
                randomEventChance = 15; // 15% chance for random events
                kamranBoostAmount = 3000; // Lower boost amount
                break;
            case "Medium":
                player.setBalance(50_000);
                randomEventChance = 20; // 20% chance for random events
                kamranBoostAmount = 5000; // Standard boost amount
                break;
            case "Hard":
                player.setBalance(25_000); // Even less starting money
                randomEventChance = 35; // 35% chance for random events
                kamranBoostAmount = 8000; // Higher boost amount
                
                // Apply harder maintenance costs for all buildings
                for (Building building : player.getBuildings()) {
                    int currentMaintenance = building.getMaintenance();
                    // We can't modify maintenance directly as it's final, but we could handle this elsewhere
                }
                break;
        }
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
        applyDifficultySettings();
    }
    
    public boolean upgradeBuilding(Building building) {
        return gameState.getPlayer().upgradeBuilding(building);
    }
    
    public void nextTurn() {
        if (!isGameOver()) {
            gameState.getPlayer().clearLog(getGameStatus());
            gameState.nextTurn();
            int num = ThreadLocalRandom.current().nextInt(100); // 0 to 99
            
            // Random Event with variable chance based on difficulty
            if (num >= (100 - randomEventChance)) {
                RandomEvent[] events;
                
                if (difficulty.equals("Hard")) {
                    // Add more negative events for hard difficulty
                    events = new RandomEvent[] {
                        new BonusRentEvent(),
                        new EmergencyMaintenanceEvent(),
                        new EarthquakeEvent(),
                        new KamranBoostEvent(kamranBoostAmount),
                        new EmergencyMaintenanceEvent(), // Duplicate to increase chance
                        new MarketCrashEvent(),
                        new PropertyTaxEvent()
                    };
                } else {
                    events = new RandomEvent[] {
                        new BonusRentEvent(),
                        new EmergencyMaintenanceEvent(),
                        new EarthquakeEvent(),
                        new KamranBoostEvent(kamranBoostAmount)
                    };
                }
                
                RandomEvent event = events[(int) (Math.random() * events.length)];
                String result = event.apply(gameState);
                gameState.getPlayer().addLog("Random Event: " + result);
                
                // For Hard difficulty, there's a chance of multiple events in one turn
                if (difficulty.equals("Hard") && ThreadLocalRandom.current().nextInt(100) < 20) {
                    RandomEvent secondEvent = events[(int) (Math.random() * events.length)];
                    String secondResult = secondEvent.apply(gameState);
                    gameState.getPlayer().addLog("Second Random Event: " + secondResult);
                }
            }
        }
    }
    
    public boolean sellBuilding(Building building) {
        return gameState.getPlayer().sellBuilding(building);
    }
    
    public boolean isGameOver() {
        return gameState.isGameOver();
    }

    public String getGameStatus() {
        return gameState.getGameStatus();
    }

    public String getWinner() {
        int playerWorth = gameState.getPlayer().getNetWorth();
        int opponentWorth = gameState.getOpponent().getWealth();
        if (playerWorth > opponentWorth) {
            return "You Win! Your net worth is higher.";
        } else if (playerWorth < opponentWorth) {
            return "Kamran Holding Wins!";
        } else {
            return "It's a Draw!";
        }
    }
}