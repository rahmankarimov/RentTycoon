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
            writer.write("balance=" + state.getPlayer().getBalance());
            writer.newLine();
            writer.write("turn=" + state.getTurn());
            writer.newLine();

            List<String> buildingStrings = new ArrayList<>();
            for (Building b : state.getPlayer().getBuildings()) {
                buildingStrings.add(b.getName() + ":" + b.isUpgraded());
            }
            writer.write("buildings=" + String.join(",", buildingStrings));
            writer.newLine();

        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
        }
    }

    public static GameState loadGame(String filename) {
        int balance = 0;
        int turn = 1;
        List<Building> buildings = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("balance=")) {
                    balance = Integer.parseInt(line.split("=")[1]);
                } else if (line.startsWith("turn=")) {
                    turn = Integer.parseInt(line.split("=")[1]);
                } else if (line.startsWith("buildings=")) {
                    String[] buildingData = line.substring(10).split(",");
                    for (String b : buildingData) {
                        String[] parts = b.split(":");
                        String name = parts[0].trim();
                        boolean upgraded = Boolean.parseBoolean(parts[1]);

                        Building building = BuildingFactory.createBuildingByName(name);
                        if (building != null) {
                            if (upgraded) building.upgrade();
                            buildings.add(building);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading game: " + e.getMessage());
        }

        Player player = new Player(balance);
        buildings.forEach(player::buyBuilding);
        Opponent opponent = new Opponent(50000); // default value
        GameState state = new GameState(player, opponent);
        for (int i = 1; i < turn; i++) {
            state.nextTurn(); // turn-u artırmaq üçün
        }
        return state;
    }
}
