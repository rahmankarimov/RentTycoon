package core;

import model.Opponent;
import model.Player;

public class GameState {
    private int turn;
    private final int maxTurns = 50;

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
    public void setTurnWithoutEvents(int targetTurn) {
        if (targetTurn < 1) targetTurn = 1;
        this.turn = targetTurn;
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
        return "Turn: " + turn + "              " +
        "              Balance: "+player.getBalance()+ "              " +
               opponent.toString();
    }
}
