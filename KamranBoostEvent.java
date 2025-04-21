import model.GameState;

public class KamranBoostEvent implements RandomEvent {
    @Override
    public String apply(GameState state) {
        state.getOpponent().addWealth(5000);
        return "📈 Kamran Holding received 5000 AZN boost!";
    }
}
