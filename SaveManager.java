import java.io.*;
import java.util.ArrayList;
import java.util.List;

import model.Building;
import model.GameState;
import model.Opponent;
import model.Player;

public class SaveManager {

    public static void saveGame(GameState state, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("version=1");
            writer.newLine();
            writer.write("player_balance=" + state.getPlayer().getBalance());
            writer.newLine();
            writer.write("opponent_balance=" + state.getOpponent().getWealth());
            writer.newLine();
            writer.write("turn=" + state.getTurn());
            writer.newLine();

            List<String> buildingStrings = new ArrayList<>();
            for (Building b : state.getPlayer().getBuildings()) {
                buildingStrings.add(b.getName() + ":" + b.isUpgraded());
            }
            writer.write("player_buildings=" + String.join(",", buildingStrings));
            writer.newLine();

        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
        }
    }

    public static GameState loadGame(String filename) {
        int playerBalance = 0;
        int opponentBalance = 0;
        int turn = 1;
        List<Building> buildings = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("player_balance=")) {
                    playerBalance = Integer.parseInt(line.substring("player_balance=".length()).trim());
                } else if (line.startsWith("opponent_balance=")) {
                    opponentBalance = Integer.parseInt(line.substring("opponent_balance=".length()).trim());
                } else if (line.startsWith("turn=")) {
                    turn = Integer.parseInt(line.substring("turn=".length()).trim());
                } else if (line.startsWith("player_buildings=")) {
                    String data = line.substring("player_buildings=".length()).trim();
                    if (!data.isEmpty()) {
                        String[] buildingEntries = data.split(",");
                        for (String entry : buildingEntries) {
                            String[] parts = entry.split(":");
                            if (parts.length == 2) {
                                String name = parts[0].trim();
                                boolean upgraded = Boolean.parseBoolean(parts[1].trim());

                                Building building = BuildingFactory.createBuildingByName(name);
                                if (building != null) {
                                    if (upgraded) building.upgrade();
                                    buildings.add(building);
                                }
                            }
                        }
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading game: " + e.getMessage());
            return null;
        }

        // Restore Player and Opponent
        Player player = new Player(0);
        for (Building b : buildings) {
            player.restoreBuilding(b); // must be implemented
        }
        player.setBalance(playerBalance); // must be implemented

        Opponent opponent = new Opponent(opponentBalance);
        GameState state = new GameState(player, opponent);
        state.setTurnWithoutEvents(turn); // must be implemented

        return state;
    }
}