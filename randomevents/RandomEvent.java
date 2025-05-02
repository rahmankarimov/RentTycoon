package randomevents;
import core.GameState;
public interface RandomEvent {
    String apply(GameState state);
}
