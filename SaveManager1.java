import java.io.*;
import java.util.*;

public class SaveManager1 {

    private static final String SAVE_FILE = "savegame.txt";

    public static void saveGame(GameState state) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_FILE))) {
            writer.write("balance=" + state.getBalance());
            writer.newLine();

            writer.write("turn=" + state.getTurn());
            writer.newLine();

            StringBuilder buildingsLine = new StringBuilder("buildings=");
            for (Map.Entry<String, Boolean> entry : state.getBuildings().entrySet()) {
                buildingsLine.append(entry.getKey())
                        .append(":")
                        .append(entry.getValue())
                        .append(",");
            }
            if (!state.getBuildings().isEmpty()) {
                buildingsLine.setLength(buildingsLine.length() - 1);
            }
            writer.write(buildingsLine.toString());

            System.out.println(" Game saved successfully.");
        } catch (IOException e) {
            System.err.println(" Failed to save game: " + e.getMessage());
        }
    }

    public static GameState loadGame() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            int balance = 0;
            int turn = 0;
            Map<String, Boolean> buildings = new HashMap<>();

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("balance=")) {
                    balance = Integer.parseInt(line.split("=")[1]);
                } else if (line.startsWith("turn=")) {
                    turn = Integer.parseInt(line.split("=")[1]);
                } else if (line.startsWith("buildings=")) {
                    String[] buildingEntries = line.substring("buildings=".length()).split(",");
                    for (String entry : buildingEntries) {
                        String[] parts = entry.split(":");
                        if (parts.length == 2) {
                            buildings.put(parts[0], Boolean.parseBoolean(parts[1]));
                        }
                    }
                }
            }

            System.out.println("Game loaded successfully.");
            return new GameState(balance, turn, buildings);

        } catch (IOException | NumberFormatException e) {
            System.err.println(" Failed to load game: " + e.getMessage());
            return null;
        }
    }
}
