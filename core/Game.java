package core;
import model.Opponent;
import model.Player;
import ui.UIManager;
public class Game {
    public static void main(String[] args) {
        Player player = new Player(100000);
        Opponent opponent = new Opponent(10000);
        GameState gameState = new GameState(player, opponent);
        GameEngine engine = new GameEngine(gameState);
        new UIManager(engine);
    }
}
