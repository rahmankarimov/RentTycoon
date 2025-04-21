package model;

public class GameState {
    private int turn;
    private final int maxTurns = 15;

    private Player player;
    private Opponent opponent;

    public GameState(Player player, Opponent opponent) {
        this.turn = 1;
        this.player = player;
        this.opponent = opponent;
    }

    public int getTurn() {
        return turn;
    }

    public boolean isGameOver() {
        return turn > maxTurns;
    }

    public void nextTurn() {
        if (!isGameOver()) {
            player.collectRent();
            player.payMaintenance();
            opponent.growWealth();
            turn++;
        }
    }

    public Player getPlayer() {
        return player;
    }

    public Opponent getOpponent() {
        return opponent;
    }

    public String getGameStatus() {
        return "Turn: " + turn + "\n" +
               player.toString() + "\n" +
               opponent.toString();
    }
}
