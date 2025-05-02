package core;
import java.util.concurrent.ThreadLocalRandom;

import buildings.Building;
import model.Player;
import randomevents.BonusRentEvent;
import randomevents.EarthquakeEvent;
import randomevents.EmergencyMaintenanceEvent;
import randomevents.KamranBoostEvent;
import randomevents.RandomEvent;

public class GameEngine {
    public GameState gameState;
    private String difficulty;
    public GameEngine(GameState gameState) {
        this.gameState = gameState;
    }

    public boolean buyBuilding(Building building) {
        return gameState.getPlayer().buyBuilding(building);
    }
    private void applyDifficultySettings() {
        Player player = gameState.getPlayer();

        switch (difficulty) {
            case "Easy":
                player.setBalance(100_000);
                break;
            case "Medium":
                player.setBalance(50_000);
                break;
            case "Hard":
                player.setBalance(30_000);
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
            //  Random Event 20% şansla
            if (num >= 80) {
                RandomEvent[] events = {
                    new BonusRentEvent(),
                    new EmergencyMaintenanceEvent(),
                    new EarthquakeEvent(),
                    new KamranBoostEvent()
                };
                RandomEvent event = events[(int) (Math.random() * events.length)];
                String result = event.apply(gameState);
                gameState.getPlayer().addLog("Random Event: " + result);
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
