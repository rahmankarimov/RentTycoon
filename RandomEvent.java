import model.GameState;

public interface RandomEvent {
    String apply(GameState state);
}
