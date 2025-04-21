import model.Building;
import model.GameState;

public class GameEngine {
     GameState gameState;

    public GameEngine(GameState gameState) {
        this.gameState = gameState;
    }

    public boolean buyBuilding(Building building) {
        return gameState.getPlayer().buyBuilding(building);
    }

    public boolean upgradeBuilding(Building building) {
        return gameState.getPlayer().upgradeBuilding(building);
    }

    public void nextTurn() {
        if (!isGameOver()) {
            gameState.nextTurn();
    
            // 🔁 Random Event 20% şansla
            if (Math.random() < 0.2) {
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
