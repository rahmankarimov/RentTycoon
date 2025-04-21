import model.GameState;
import model.Opponent;
import model.Player;

public class Game {
    public static void main(String[] args) {
        Player player = new Player(1000000);
        Opponent opponent = new Opponent(10000);
        GameState gameState = new GameState(player, opponent);
        GameEngine engine = new GameEngine(gameState);
        new UIManager(engine);
    }
}
